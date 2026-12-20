package com.example.rowch.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(
        entities = {Article.class, Phrase.class},
        version = 1,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    public abstract ArticleDao articleDao();

    public abstract PhraseDao phraseDao();

    private static AppDatabase instance;

    public static synchronized AppDatabase get(Context context) {

        if (instance == null) {

            instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "rowch.db"
                    )
                    .allowMainThreadQueries()
                    .build();

            Seed.populate(instance);
        }

        return instance;
    }
}
