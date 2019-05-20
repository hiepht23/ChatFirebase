package com.hthiep.chatfirebase.fragment;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.hthiep.chatfirebase.R;

public class FragmentHistory extends Fragment {

    public FragmentHistory(){

    }
    public static FragmentHistory newInstance(String param1,String param2){
        FragmentHistory fragmentHistory=new FragmentHistory();
        Bundle args=new Bundle();
        fragmentHistory.setArguments(args);
        return fragmentHistory;
    }
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_history, container, false);
        return view;
    }
}

