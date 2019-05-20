package com.hthiep.chatfirebase.fragment;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.hthiep.chatfirebase.R;

public class FragmentMessages extends Fragment {

    public FragmentMessages(){

    }

    public static FragmentMessages newInstance(String param1,String param2){
        FragmentMessages fragmentMessages=new FragmentMessages();
        Bundle args=new Bundle();
        fragmentMessages.setArguments(args);
        return fragmentMessages;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_messages, container, false);
        return view;
    }
}
