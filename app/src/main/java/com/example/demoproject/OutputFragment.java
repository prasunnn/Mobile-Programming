package com.example.demoproject;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class OutputFragment extends Fragment {
TextView tres;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v1 = inflater.inflate(R.layout.fragment_output, container, false);
        tres = v1.findViewById(R.id.txtoutput);
        Bundle bn = this.getArguments();
        int roll =  bn.getInt("Roll");
        String name = bn.getString("Name");
        tres.setText("Student Roll = "+ roll +"\nStudent Name = "+ name);

        return v1;
    }
}