package com.example.rowch;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class LanguageActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_language);
        Ui.applyInsets(findViewById(R.id.root));

        findViewById(R.id.cardMakrani).setOnClickListener(v -> choose("Makrani"));
        findViewById(R.id.cardSuleimani).setOnClickListener(v -> choose("Suleimani"));
    }

    private void choose(String dialect) {
        SharedPreferences sp = getSharedPreferences("aghosh", MODE_PRIVATE);
        sp.edit().putString("dialect", dialect).apply();
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
