package com.hthiep.chatfirebase.fragment;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.hthiep.chatfirebase.R;

public class FragmentContact extends Fragment {

    public FragmentContact() {

    }

    public static FragmentContact newInstance(String param1, String param2) {
        FragmentContact fragmentContact = new FragmentContact();
        Bundle args = new Bundle();
        fragmentContact.setArguments(args);
        return fragmentContact;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_contact, container, false);
        return view;
    }

}
