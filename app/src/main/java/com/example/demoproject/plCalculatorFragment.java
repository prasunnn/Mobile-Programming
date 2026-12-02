package com.example.demoproject;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class plCalculatorFragment extends Fragment {
EditText t1,t2;
Button b1;
TextView res;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_pl_calculator, container, false);
        t1 = v.findViewById(R.id.editsp);
        t2 = v.findViewById(R.id.editcp);
        b1 = v.findViewById(R.id.btnprofit);
        res = v.findViewById(R.id.profitres);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double sp= Double.parseDouble(t1.getText().toString());
                double cp = Double.parseDouble(t2.getText().toString());
                if(sp>=cp) {
                    double p = ((sp - cp)/cp) * 100;
                    res.setText("Profit % = " + p);
                }
                else{
                    double l = ((cp-sp)/cp)*100;
                    res.setText("Loss % = "+l);
                }
            }
        });

        return v;
    }
}