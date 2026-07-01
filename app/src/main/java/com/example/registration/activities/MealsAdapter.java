package com.example.registration.activities;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.registration.R;
import com.example.registration.models.Meal;

import java.util.ArrayList;

public class MealsAdapter extends RecyclerView.Adapter<MealsAdapter.MealViewHolder> {

    private ArrayList<Meal> mealList;
    private ArrayList<Meal> originalList;

    public MealsAdapter(ArrayList<Meal> mealList) {
        this.mealList = new ArrayList<>(mealList);
        this.originalList = new ArrayList<>(mealList);
    }

    @NonNull
    @Override
    public MealViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_meal, parent, false);
        return new MealViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MealViewHolder holder, int position) {
        Meal meal = mealList.get(position);
        holder.txtMealName.setText(meal.getStrMeal());
        Glide.with(holder.imgMealThumb.getContext())
                .load(meal.getStrMealThumb())
                .into(holder.imgMealThumb);

        holder.itemView.setOnClickListener(v -> {
            Context context = v.getContext();
            Intent intent = new Intent(context, MealDetailActivity.class);
            intent.putExtra("ID_MEAL", meal.getIdMeal());
            context.startActivity(intent);
        });
    }


    @Override
    public int getItemCount() {
        return mealList.size();
    }

    public void filter(String text) {
        mealList.clear();
        if (text.isEmpty()) {
            mealList.addAll(originalList);
        } else {
            text = text.toLowerCase();
            for (Meal meal : originalList) {
                if (meal.getStrMeal().toLowerCase().contains(text)) {
                    mealList.add(meal);
                }
            }
        }
        notifyDataSetChanged();
    }

    static class MealViewHolder extends RecyclerView.ViewHolder {
        ImageView imgMealThumb;
        TextView txtMealName;

        MealViewHolder(@NonNull View itemView) {
            super(itemView);
            imgMealThumb = itemView.findViewById(R.id.imgMealThumb);
            txtMealName = itemView.findViewById(R.id.txtMealName);
        }
    }
}
