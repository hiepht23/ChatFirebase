package com.hthiep.chatfirebase;

import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.GoogleAuthProvider;
import com.orhanobut.logger.AndroidLogAdapter;
import com.orhanobut.logger.Logger;

import es.dmoral.toasty.Toasty;

public class SignUpActivity extends AppCompatActivity {
    private EditText edtUsername, edtPassword;
    private Button btnSignUp,btnGoogle;
    private ProgressBar progressBar;
    private FirebaseAuth auth;
    //a constant for detecting the login intent result
    private static final int RC_SIGN_IN = 100;
    private GoogleSignInClient mGoogleSignInClient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);
        init();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        //if the requestCode is the Google Sign In code that we defined at starting
        if (requestCode == RC_SIGN_IN) {

            //Getting the GoogleSignIn Task
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
            try {
                //Google Sign In was successful, authenticate with Firebase
                GoogleSignInAccount account = task.getResult(ApiException.class);
                //authenticating with firebase
                firebaseAuthWithGoogle(account);
            } catch (ApiException e) {
                Toasty.error(getApplicationContext(),e.getMessage(),Toasty.LENGTH_SHORT,true).show();
                Logger.e(e.getMessage());
            }
        }
    }

    public void init() {
        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        btnSignUp = findViewById(R.id.btnSignUp);
        progressBar = findViewById(R.id.progressBar);
        btnGoogle=findViewById(R.id.btnGoogle);
        // initialize logger
        Logger.addLogAdapter(new AndroidLogAdapter());

        // config toasty
        Toasty.Config.getInstance().apply();

        // google sign in
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(getString(R.string.default_web_client_id))
                .requestEmail()
                .build();
        //Then we will get the GoogleSignInClient object from GoogleSignIn class
        mGoogleSignInClient = GoogleSignIn.getClient(this, gso);

        //get firebase auth instance
        auth = FirebaseAuth.getInstance();

        //event sign in with google
        btnGoogle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                progressBar.setVisibility(View.VISIBLE);
                signInGoogle();
            }
        });

        // event sign up
        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = edtUsername.getText().toString();
                final String password = edtPassword.getText().toString();
                if (TextUtils.isEmpty(username)) {
                    Toasty.error(getApplicationContext(), "Nhập tên tài khoản!", Toast.LENGTH_SHORT, true).show();
//                    Toast.makeText(getApplicationContext(),"Nhập tên tài khoản!",Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(password)) {
                    Toasty.error(getApplicationContext(), "Nhập mật khẩu!", Toast.LENGTH_SHORT, true).show();
//                    Toast.makeText(getApplicationContext(),"Nhập mật khẩu!",Toast.LENGTH_SHORT).show();
                    return;
                }
                progressBar.setVisibility(View.VISIBLE);
                auth.createUserWithEmailAndPassword(username, password).addOnCompleteListener(SignUpActivity.this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        Toasty.success(getApplicationContext(), R.string.regis_success, Toast.LENGTH_SHORT, true).show();
//                        Toast.makeText(getApplicationContext(),R.string.regis_success,Toast.LENGTH_SHORT).show();
                        progressBar.setVisibility(View.GONE);
                        if (!task.isSuccessful()) {
                            Toasty.error(getApplicationContext(), task.getException().getMessage(), Toast.LENGTH_SHORT, true).show();
//                            Toast.makeText(getApplicationContext(),R.string.regis_fail,Toast.LENGTH_SHORT).show();
                            Logger.e(task.getException().toString());
                        } else {
                            Intent intent = new Intent(SignUpActivity.this, SignInActivity.class);
                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                            startActivity(intent);
                            finish();
                        }
                    }
                });
            }
        });
    }
    private void firebaseAuthWithGoogle(GoogleSignInAccount acct) {
        Logger.d("firebaseAuthWithGoogle:" + acct.getId());
        //getting the auth credential
        AuthCredential credential = GoogleAuthProvider.getCredential(acct.getIdToken(), null);

        //Now using firebase we are signing in the user here
        auth.signInWithCredential(credential)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        progressBar.setVisibility(View.GONE);
                        if (!task.isSuccessful()) {
                            Logger.e(task.getException().getMessage());
                            Toasty.error(getApplicationContext(),task.getException().getMessage(),Toast.LENGTH_SHORT,true).show();
                        } else {
                            // If sign in fails, display a message to the user.
                            Intent intent = new Intent(SignUpActivity.this, MainActivity.class);
                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                            startActivity(intent);
                            Toasty.success(getApplicationContext(),R.string.signin_success,Toasty.LENGTH_SHORT,true).show();
                            finish();
                        }
                    }
                });
    }
    public void signInGoogle(){
        //getting the google signin intent
        Intent signInIntent = mGoogleSignInClient.getSignInIntent();

        //starting the activity for result
        startActivityForResult(signInIntent, RC_SIGN_IN);
    }
}
