package com.example.myroom_a193543.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.myroom_a193543.entities.Food;

import java.util.List;

@Dao
public interface FoodDao {
    @Insert
    void insertFood(Food food);
    @Update
    void updateFood(Food food);
    @Delete
    void deleteFood(Food food);
    @Query("Select * from Food")
    List<Food> getAllFood();
}
