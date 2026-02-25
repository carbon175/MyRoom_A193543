package com.example.myroom_a193543.entities;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName="Food")
public class Food {
   @NonNull
   @PrimaryKey(autoGenerate = true)
   @ColumnInfo(name="Food_id")
   int FoodID;

   @NonNull
   @ColumnInfo(name="Food_name")
    String FoodName;

    @NonNull
    @ColumnInfo(name="food_price")
    float FoodPrice;

    public Food(int FoodID) {
        this.FoodID = FoodID;
    }

    public Food(@NonNull String FoodName, float FoodPrice) {
        this.FoodName = FoodName;
        this.FoodPrice = FoodPrice;
    }

    public Food(int FoodID, @NonNull String FoodName, float FoodPrice) {
        this.FoodID = FoodID;
        this.FoodName = FoodName;
        this.FoodPrice = FoodPrice;
    }

    public Food() {

    }

    public int getFoodID() {
        return FoodID;
    }

    public void setFoodID(int FoodID) {
        this.FoodID = FoodID;
    }

    @NonNull
    public String getFoodName() {
        return FoodName;
    }

    public void setFoodName(@NonNull String FoodName) {
        this.FoodName = FoodName;
    }

    public float getFoodPrice() {
        return FoodPrice;
    }

    public void setFoodPrice(float FoodPrice) {
        this.FoodPrice = FoodPrice;
    }
}
