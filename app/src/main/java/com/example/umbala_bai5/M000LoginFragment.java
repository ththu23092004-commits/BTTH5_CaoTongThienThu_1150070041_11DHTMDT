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

public class M000LoginFragment extends Fragment {
    private EditText edtEmail, edtPass;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.m000_frg_login, container, false);
        initView(rootView);
        return rootView;
    }

    private void initView(View v) {
        edtEmail = v.findViewById(R.id.edt_email);
        edtPass = v.findViewById(R.id.edt_pass);
        v.findViewById(R.id.tv_login).setOnClickListener(v1 -> login(edtEmail.getText().toString(), edtPass.getText().toString()));
        v.findViewById(R.id.tv_register).setOnClickListener(v1 -> gotoRegisterScreen());
    }

    private void gotoRegisterScreen() {
        ((MainActivity) getActivity()).gotoRegisterScreen();
    }

    private void login(String email, String pass) {
        SharedPreferences pref = getActivity().getSharedPreferences(MainActivity.SAVE_PREF, Context.MODE_PRIVATE);
        String savedPass = pref.getString(email, null);
        if (savedPass == null || !savedPass.equals(pass)) {
            Toast.makeText(getActivity(), "Invalid login", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(getActivity(), "Login successful", Toast.LENGTH_SHORT).show();
        }
    }
}
