package com.example.demoproject;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

public class InputFragment extends Fragment {
EditText t1,t2;
Button b1;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v =  inflater.inflate(R.layout.fragment_input, container, false);
        t1=v.findViewById(R.id.sroll);
        t2=v.findViewById(R.id.sname);
        b1=v.findViewById(R.id.sendoutput);

        b1.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                int roll = Integer.parseInt(t1.getText().toString());
                String name = t2.getText().toString();
                Bundle bn = new Bundle();
                bn.putInt("Roll",roll);
                bn.putString("Name",name);

                OutputFragment of = new OutputFragment();
                of.setArguments(bn);
                FragmentTransaction ft = getActivity().getSupportFragmentManager().beginTransaction();
                ft.replace(R.id.outputContainer,of);
                ft.commit();
            }
        });
        return v;
    }
}