package com.example.registration.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.example.registration.R;
import com.example.registration.models.Category;
import com.example.registration.services.DataServices;

import java.util.ArrayList;

public class CategoriesActivity extends AppCompatActivity {

    private RecyclerView recyclerViewCategories;
    private CustomeAdapter customeAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categories);

        recyclerViewCategories = findViewById(R.id.recyclerViewCategories);

        recyclerViewCategories.setLayoutManager(new LinearLayoutManager(this));

        DataServices ds = new DataServices();
        ArrayList<Category> categories = ds.getAllCategories();

        customeAdapter = new CustomeAdapter(categories);

        recyclerViewCategories.setAdapter(customeAdapter);
    }
}
