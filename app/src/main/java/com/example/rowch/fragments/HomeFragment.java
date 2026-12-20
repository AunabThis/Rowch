package com.example.rowch.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.rowch.MainActivity;
import com.example.rowch.R;
import com.example.rowch.Ui;
import com.example.rowch.ai.NetUtil;
import java.util.Random;

public class HomeFragment extends Fragment {

    private static final String[] TIPS = {
            "Go to every antenatal checkup, even when you feel well.",
            "Take your iron and folic acid tablets as your health worker advises.",
            "Start breastfeeding within the first hour after birth.",
            "Plan your transport to the hospital before labour begins.",
            "If the baby moves much less than usual, seek care the same day."
    };

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_home, container, false);

        String dialect = requireContext().getSharedPreferences("aghosh", Context.MODE_PRIVATE)
                .getString("dialect", "Makrani");
        ((TextView) v.findViewById(R.id.tvDialect)).setText("🗣 " + dialect);
        ((TextView) v.findViewById(R.id.tvTip)).setText(TIPS[new Random().nextInt(TIPS.length)]);

        MainActivity main = (MainActivity) requireActivity();
        v.findViewById(R.id.cardLibrary).setOnClickListener(x -> main.navigateTo(R.id.nav_library));
        v.findViewById(R.id.cardCheck).setOnClickListener(x -> main.navigateTo(R.id.nav_check));
        v.findViewById(R.id.cardTranslate).setOnClickListener(x -> main.navigateTo(R.id.nav_translate));
        v.findViewById(R.id.cardAsk).setOnClickListener(x -> main.navigateTo(R.id.nav_ask));
        v.findViewById(R.id.btnEmergency).setOnClickListener(x -> Ui.dialEmergency(requireContext()));
        return v;
    }

    @Override
    public void onResume() {
        super.onResume();
        View v = getView();
        if (v == null) return;
        boolean online = NetUtil.isOnline(requireContext());
        ((TextView) v.findViewById(R.id.tvStatus))
                .setText(online ? "🟢 Online mode" : "📴 Offline mode");
    }
}
