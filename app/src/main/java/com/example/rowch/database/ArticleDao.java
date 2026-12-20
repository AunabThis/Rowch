package com.example.rowch.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ArticleDao {
    @Query("SELECT * FROM articles ORDER BY id")
    List<Article> getAll();

    @Query("SELECT COUNT(*) FROM articles")
    int count();

    @Insert
    void insertAll(List<Article> items);
}
