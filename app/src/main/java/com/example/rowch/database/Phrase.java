package com.example.rowch.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "phrases")
public class Phrase {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String category;
    public String english;
    public String urdu;
    public String makrani;   // fill with verified Balochi (Makrani)
    public String suleimani; // fill with verified Balochi (Suleimani)

    public static Phrase of(String category, String english, String urdu) {
        Phrase p = new Phrase();
        p.category = category;
        p.english = english;
        p.urdu = urdu;
        p.makrani = "";
        p.suleimani = "";
        return p;
    }
}
