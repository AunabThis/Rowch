package com.example.rowch;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.rowch.database.AppDatabase;
import com.example.rowch.fragments.AssistantFragment;
import com.example.rowch.fragments.CheckFragment;
import com.example.rowch.fragments.HomeFragment;
import com.example.rowch.fragments.LibraryFragment;
import com.example.rowch.fragments.TranslateFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView nav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Ui.applyInsets(findViewById(R.id.root));

        AppDatabase.get(this); // creates and fills the offline database on first launch

        nav = findViewById(R.id.bottomNav);
        nav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            Fragment f;
            if (id == R.id.nav_library) f = new LibraryFragment();
            else if (id == R.id.nav_check) f = new CheckFragment();
            else if (id == R.id.nav_translate) f = new TranslateFragment();
            else if (id == R.id.nav_ask) f = new AssistantFragment();
            else f = new HomeFragment();
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.container, f).commit();
            return true;
        });

        if (savedInstanceState == null) nav.setSelectedItemId(R.id.nav_home);
    }

    /** Used by dashboard cards to jump to a tab. */
    public void navigateTo(int menuId) {
        nav.setSelectedItemId(menuId);
    }
}
