package com.example.rowch.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "articles")
public class Article {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String emoji;
    public String category;
    public String title;
    public String summary;
    public String body;
    public String keywords;

    public static Article of(String emoji, String category, String title,
                             String summary, String body, String keywords) {
        Article a = new Article();
        a.emoji = emoji;
        a.category = category;
        a.title = title;
        a.summary = summary;
        a.body = body;
        a.keywords = keywords;
        return a;
    }
}
