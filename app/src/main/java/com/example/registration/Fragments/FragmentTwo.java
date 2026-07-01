package com.example.registration.Fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.registration.activities.LoginActivity;
import com.example.registration.R;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link FragmentTwo#newInstance} factory method to
 * create an instance of this fragment.
 */
public class FragmentTwo extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public FragmentTwo() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment FragmentTwo.
     */
    // TODO: Rename and change types and number of parameters
    public static FragmentTwo newInstance(String param1, String param2) {
        FragmentTwo fragment = new FragmentTwo();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_two, container, false);
        Button button1 = view.findViewById(R.id.registerButton);
        EditText emailEditText = view.findViewById(R.id.editTextEmail);
        EditText password = view.findViewById(R.id.editTextPassword);
        EditText confirmPassword = view.findViewById(R.id.editTextConfirmationPassword);
        EditText phone = view.findViewById(R.id.editTextPhone);
        EditText firstName = view.findViewById(R.id.editTextFirstName);
        EditText lastName = view.findViewById(R.id.editTextLastName);
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(firstName.getText().toString().trim().isEmpty())
                {
                    Toast.makeText(getContext(), "Please enter your first name", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(lastName.getText().toString().trim().isEmpty())
                {
                    Toast.makeText(getContext(), "Please enter your last name", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(emailEditText.getText().toString().trim().isEmpty())
                {
                    Toast.makeText(getContext(), "Email cannot be empty", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(password.getText().toString().trim().isEmpty()||confirmPassword.getText().toString().trim().isEmpty())
                {
                    Toast.makeText(getContext(), "Password cannot be empty", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(phone.getText().toString().trim().isEmpty())
                {
                    Toast.makeText(getContext(), "Phone cannot be empty", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(password.getText().toString().trim().equals(confirmPassword.getText().toString().trim())) {
                    LoginActivity mainActivity = (LoginActivity) getActivity();
                    mainActivity.register(view);
                }
                else
                {
                    Toast.makeText(getContext(), "Passwords are different", Toast.LENGTH_SHORT).show();
                    return;
                }
            }
        }

        );

        return view;
    }


}