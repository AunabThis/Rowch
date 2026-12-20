package com.example.rowch.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface PhraseDao {

    @Query("SELECT * FROM phrases ORDER BY id")
    List<Phrase> getAll();

    @Query("SELECT COUNT(*) FROM phrases")
    int count();

    @Insert
    void insertAll(List<Phrase> items);
}
