package com.example.umbala_bai5;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class M001RegisterFragment extends Fragment {
    private EditText edtEmail, edtPass, edtRepass;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.m001_frg_register, container, false);
        initView(rootView);
        return rootView;
    }

    private void initView(View v) {
        edtEmail = v.findViewById(R.id.edt_email);
        edtPass = v.findViewById(R.id.edt_pass);
        edtRepass = v.findViewById(R.id.edt_re_pass);
        v.findViewById(R.id.tv_register).setOnClickListener(v1 -> register(edtEmail.getText().toString(), edtPass.getText().toString(), edtRepass.getText().toString()));
    }

    private void register(String email, String pass, String repass) {
        if (email.isEmpty() || pass.isEmpty() || repass.isEmpty()) {
            Toast.makeText(getActivity(), "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!pass.equals(repass)) {
            Toast.makeText(getActivity(), "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }
        SharedPreferences pref = getActivity().getSharedPreferences(MainActivity.SAVE_PREF, Context.MODE_PRIVATE);
        pref.edit().putString(email, pass).apply();
        Toast.makeText(getActivity(), "Registration successful", Toast.LENGTH_SHORT).show();
        gotoLoginScreen();
    }

    private void gotoLoginScreen() {
        ((MainActivity) getActivity()).gotoLoginScreen();
    }
}
