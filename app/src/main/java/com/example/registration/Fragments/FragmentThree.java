package com.example.registration.Fragments;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.registration.R;
import com.example.registration.models.Student;
import com.example.registration.models.Category;
import com.example.registration.services.DataServices;
import com.example.registration.activities.CustomeAdapter; // או הנתיב שבו נמצא ה-Adapter
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class FragmentThree extends Fragment {

    private TextView textViewUserName;
    private RecyclerView recyclerCategories;
    private CustomeAdapter customeAdapter;

    public FragmentThree() {
        // Required empty public constructor
    }

    public static FragmentThree newInstance(String param1, String param2) {
        FragmentThree fragment = new FragmentThree();
        Bundle args = new Bundle();

        args.putString("param1", param1);
        args.putString("param2", param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_three, container, false);

        textViewUserName = view.findViewById(R.id.textViewUserName);
        recyclerCategories = view.findViewById(R.id.recyclerCategories);


        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("users");
        String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        databaseReference.child(userId).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Log.d("FragmentThree", "Snapshot: " + snapshot.toString());

                Student s1 = snapshot.getValue(Student.class);
                if (s1 != null) {
                    String firstName = s1.getFirstName();
                    textViewUserName.setText("Welcome, " + firstName + "!");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });


        DataServices ds = new DataServices();
        ArrayList<Category> categories = ds.getAllCategories();
        Log.d("FragmentThree", "Number of categories: " + categories.size());

        customeAdapter = new CustomeAdapter(categories);
        recyclerCategories.setAdapter(customeAdapter);

        return view;
    }
}
