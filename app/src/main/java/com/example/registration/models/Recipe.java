package com.example.registration.models;

public class Recipe {
    private String name;
    private String ingredients;
    private String image;

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    private String instructions;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Recipe(String name, String ingredients, String image, String instructions) {
        this.name = name;
        this.ingredients = ingredients;
        this.image = image;
        this.instructions = instructions;
    }
}
