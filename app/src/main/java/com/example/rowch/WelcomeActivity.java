package com.example.rowch;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);
        Ui.applyInsets(findViewById(R.id.root));

        findViewById(R.id.btnStart).setOnClickListener(v ->
                startActivity(new Intent(this, LanguageActivity.class)));
    }
}
