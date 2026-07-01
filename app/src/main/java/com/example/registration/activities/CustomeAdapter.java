package com.example.registration.activities;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.registration.R;
import com.example.registration.models.Category;

import java.util.ArrayList;

public class CustomeAdapter extends RecyclerView.Adapter<CustomeAdapter.MyViewHolder> {

    private ArrayList<Category> categoryList;
    private ArrayList<Category> originalList;

    public CustomeAdapter(ArrayList<Category> categoryList) {
        this.categoryList = new ArrayList<>(categoryList);
        this.originalList = new ArrayList<>(categoryList);
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView textViewName;
        ImageView imageView;
        private ArrayList<Category> localCategories;

        public MyViewHolder(@NonNull View itemView, ArrayList<Category> localCategories) {
            super(itemView);
            this.localCategories = localCategories;

            textViewName = itemView.findViewById(R.id.txtCategoryName);
            imageView = itemView.findViewById(R.id.imgCategoryThumb);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    String categoryName = localCategories.get(position).getStrCategory();
                    Context context = itemView.getContext();
                    Intent intent = new Intent(context, MealsActivity.class);
                    intent.putExtra("CATEGORY_NAME", categoryName);
                    context.startActivity(intent);
                }
            });

        }
    }

    @NonNull
    @Override
    public CustomeAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category, parent, false);
        return new MyViewHolder(view, categoryList);
    }

    @Override
    public void onBindViewHolder(@NonNull CustomeAdapter.MyViewHolder holder, int position) {
        Category category = categoryList.get(position);

        holder.textViewName.setText(category.getStrCategory());

           Glide.with(holder.imageView.getContext())
                .load(category.getStrCategoryThumb())
                .into(holder.imageView);
    }

    @Override
    public int getItemCount() {
        return categoryList.size();
    }


}
