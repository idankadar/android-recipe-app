package com.example.registration.services;

import android.os.StrictMode;

import com.example.registration.models.Category;
import com.example.registration.models.Meal;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;

public class DataServices {

    private ArrayList<Category> arrCategory;

    public DataServices() {
        arrCategory = new ArrayList<>();
    }

    public ArrayList<Meal> getMealsByCategory(String categoryName) {
        ArrayList<Meal> mealsList = new ArrayList<>();

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);

        String sURL = "https://www.themealdb.com/api/json/v1/1/filter.php?c=" + categoryName;
        try {
            URL url = new URL(sURL);
            HttpURLConnection request = (HttpURLConnection) url.openConnection();
            request.connect();

            JsonParser jp = new JsonParser();
            JsonElement root = jp.parse(new InputStreamReader((InputStream) request.getContent()));
            JsonObject rootObj = root.getAsJsonObject();

            JsonArray mealsArray = rootObj.getAsJsonArray("meals");
            for (JsonElement je : mealsArray) {
                JsonObject obj = je.getAsJsonObject();

                String strMeal = obj.get("strMeal").getAsString();
                String strMealThumb = obj.get("strMealThumb").getAsString();
                String idMeal = obj.get("idMeal").getAsString();

                mealsList.add(new Meal(strMeal, strMealThumb, idMeal));
            }

        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return mealsList;
    }

    public ArrayList<Category> getAllCategories() {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);

        String sURL = "https://www.themealdb.com/api/json/v1/1/categories.php";
        try {
            URL url = new URL(sURL);
            HttpURLConnection request = (HttpURLConnection) url.openConnection();
            request.connect();

            JsonParser jp = new JsonParser();
            JsonElement root = jp.parse(new InputStreamReader((InputStream) request.getContent()));

            JsonObject rootObj = root.getAsJsonObject();

            JsonArray categoriesArray = rootObj.getAsJsonArray("categories");

            for (JsonElement je : categoriesArray) {
                JsonObject obj = je.getAsJsonObject();

                String strCategory = obj.get("strCategory").getAsString();
                String strCategoryThumb = obj.get("strCategoryThumb").getAsString();

                arrCategory.add(new Category(strCategory, strCategoryThumb));
            }

        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return arrCategory;
    }

}
