package com.example.registration.activities;

import androidx.appcompat.app.AppCompatActivity;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.example.registration.R;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class MealDetailActivity extends AppCompatActivity {

    private ImageView imgMealDetail;
    private TextView txtMealIngredients, txtMealInstructions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meal_detail);

        imgMealDetail = findViewById(R.id.imgMealDetail);
        txtMealIngredients = findViewById(R.id.txtMealIngredients);
        txtMealInstructions = findViewById(R.id.txtMealInstructions);

        String idMeal = getIntent().getStringExtra("ID_MEAL");
        Log.d("MealDetailActivity", "idMeal: " + idMeal);

        new LoadMealDetailTask().execute(idMeal);
    }

    private class LoadMealDetailTask extends AsyncTask<String, Void, JsonObject> {
        @Override
        protected JsonObject doInBackground(String... params) {
            String idMeal = params[0];
            String urlString = "https://www.themealdb.com/api/json/v1/1/lookup.php?i=" + idMeal;
            try {
                URL url = new URL(urlString);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.connect();
                JsonParser parser = new JsonParser();
                JsonElement root = parser.parse(new InputStreamReader((InputStream) connection.getContent()));
                JsonObject rootObj = root.getAsJsonObject();
                JsonArray mealsArray = rootObj.getAsJsonArray("meals");
                if (mealsArray != null && mealsArray.size() > 0) {
                    return mealsArray.get(0).getAsJsonObject();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }
        @Override
        protected void onPostExecute(JsonObject mealDetail) {
            if (mealDetail != null) {

                String mealThumb = mealDetail.get("strMealThumb").getAsString();
                Glide.with(MealDetailActivity.this)
                        .load(mealThumb)
                        .into(imgMealDetail);

                   StringBuilder ingredientsBuilder = new StringBuilder();
                for (int i = 1; i <= 20; i++) {
                    String ingredientKey = "strIngredient" + i;
                    String measureKey = "strMeasure" + i;
                    if (mealDetail.has(ingredientKey) && !mealDetail.get(ingredientKey).isJsonNull()) {
                        String ingredient = mealDetail.get(ingredientKey).getAsString().trim();
                        String measure = "";
                        if (mealDetail.has(measureKey) && !mealDetail.get(measureKey).isJsonNull()) {
                            measure = mealDetail.get(measureKey).getAsString().trim();
                        }
                        if (!ingredient.isEmpty()) {
                            ingredientsBuilder.append(ingredient);
                            if (!measure.isEmpty()) {
                                ingredientsBuilder.append(" - ").append(measure);
                            }
                            ingredientsBuilder.append("\n");
                        }
                    }
                }
                txtMealIngredients.setText(ingredientsBuilder.toString());

                String instructions = mealDetail.get("strInstructions").getAsString();
                txtMealInstructions.setText(instructions);
            } else {
                txtMealInstructions.setText("לא ניתן להציג פרטים");
            }
        }
    }
}
