package com.example.registration.activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;

import com.example.registration.R;
import com.example.registration.models.Meal;
import com.example.registration.services.DataServices;

import java.util.ArrayList;

public class MealsActivity extends AppCompatActivity {

    private RecyclerView recyclerMeals;
    private MealsAdapter mealsAdapter;
    private ArrayList<Meal> allMeals;
    private ArrayList<Meal> displayedMeals;
    private static final int PAGE_SIZE = 20;
    private int currentPage = 0;
    private SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meals);

        recyclerMeals = findViewById(R.id.recyclerMeals);
        searchView = findViewById(R.id.searchViewMeal);
        recyclerMeals.setLayoutManager(new LinearLayoutManager(this));

        String categoryName = getIntent().getStringExtra("CATEGORY_NAME");
        Log.d("MealsActivity", "Category name: " + categoryName);

        new LoadMealsTask().execute(categoryName);

        recyclerMeals.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                if (!recyclerView.canScrollVertically(1)) { // אם לא ניתן לגלול למטה
                    loadNextPage();
                }
            }
        });

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                if (mealsAdapter != null) {
                    mealsAdapter.filter(query);
                }
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (mealsAdapter != null) {
                    mealsAdapter.filter(newText);
                }
                return true;
            }
        });
    }

    private class LoadMealsTask extends AsyncTask<String, Void, ArrayList<Meal>> {
        @Override
        protected ArrayList<Meal> doInBackground(String... params) {
            String categoryName = params[0];
            DataServices ds = new DataServices();
            return ds.getMealsByCategory(categoryName);
        }

        @Override
        protected void onPostExecute(ArrayList<Meal> meals) {
            allMeals = meals;
            Log.d("MealsActivity", "Total meals loaded: " + allMeals.size());

            displayedMeals = new ArrayList<>();
            currentPage = 0;
            loadNextPage();

            mealsAdapter = new MealsAdapter(displayedMeals);
            recyclerMeals.setAdapter(mealsAdapter);
        }
    }

    private void loadNextPage() {
        if (allMeals == null) return;
        int start = currentPage * PAGE_SIZE;
        int end = Math.min(start + PAGE_SIZE, allMeals.size());
        if (start < end) {
            displayedMeals.addAll(allMeals.subList(start, end));
            currentPage++;
            if (mealsAdapter != null) {
                mealsAdapter.notifyDataSetChanged();
            }
        } else {
            Log.d("MealsActivity", "No more meals to load.");
        }
    }
}
