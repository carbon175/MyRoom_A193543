package com.example.myroom_a193543.entities;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.example.myroom_a193543.dao.FoodDao;

@Database(entities = {Food.class},version = 1)
public abstract class MyFoodDB extends RoomDatabase {
    public abstract FoodDao FoodDao();
}
