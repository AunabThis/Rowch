package com.example.rowch.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.rowch.R;
import com.example.rowch.Ui;
import com.example.rowch.ai.SafetyRules;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.checkbox.MaterialCheckBox;
import java.util.ArrayList;
import java.util.List;

public class CheckFragment extends Fragment {

    private final List<MaterialCheckBox> boxes = new ArrayList<>();

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_check, container, false);

        LinearLayout list = v.findViewById(R.id.llSigns);
        int pad = (int) (10 * getResources().getDisplayMetrics().density);
        for (int i = 0; i < SafetyRules.SIGNS.length; i++) {
            MaterialCheckBox cb = new MaterialCheckBox(requireContext());
            cb.setText(SafetyRules.SIGNS[i].text);
            cb.setTextSize(16);
            cb.setTextColor(ContextCompat.getColor(requireContext(), R.color.teal_dark));
            cb.setPadding(pad, pad, pad, pad);
            list.addView(cb);
            boxes.add(cb);
        }

        MaterialCardView card = v.findViewById(R.id.cardResult);
        TextView title = v.findViewById(R.id.tvResultTitle);
        TextView body = v.findViewById(R.id.tvResultBody);
        View btnCall = v.findViewById(R.id.btnCall);

        v.findViewById(R.id.btnCheck).setOnClickListener(x -> {
            boolean[] checked = new boolean[boxes.size()];
            boolean any = false;
            for (int i = 0; i < boxes.size(); i++) {
                checked[i] = boxes.get(i).isChecked();
                if (checked[i]) any = true;
            }
            int level = SafetyRules.evaluate(checked);
            card.setVisibility(View.VISIBLE);
            btnCall.setVisibility(View.GONE);

            if (level == SafetyRules.EMERGENCY) {
                card.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.alert_soft));
                title.setTextColor(ContextCompat.getColor(requireContext(), R.color.alert_red));
                title.setText("🚨 Go to a hospital now");
                body.setText("One or more of the signs you selected can be dangerous for the mother and baby. "
                        + "Get urgent professional care immediately. Do not wait for internet or for the signs to improve.");
                btnCall.setVisibility(View.VISIBLE);
            } else if (level == SafetyRules.URGENT) {
                card.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.saffron_soft));
                title.setTextColor(ContextCompat.getColor(requireContext(), R.color.saffron_dark));
                title.setText("⚠️ See a health worker today");
                body.setText("These signs need to be checked by a doctor or health worker today. "
                        + "If you get worse or notice any emergency sign, go to the hospital at once.");
            } else {
                card.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.teal_soft));
                title.setTextColor(ContextCompat.getColor(requireContext(), R.color.teal_dark));
                title.setText(any ? "✅ No warning signs found" : "Nothing selected yet");
                body.setText(any
                        ? "Keep attending your regular checkups. If you feel unwell at any time, seek care."
                        : "Tick the signs you notice, then press Check now. If you feel unwell, seek care anyway.");
            }
        });

        btnCall.setOnClickListener(x -> Ui.dialEmergency(requireContext()));

        v.findViewById(R.id.btnReset).setOnClickListener(x -> {
            for (MaterialCheckBox cb : boxes) cb.setChecked(false);
            card.setVisibility(View.GONE);
        });
        return v;
    }
}
