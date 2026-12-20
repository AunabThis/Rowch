package com.example.rowch.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rowch.R;
import com.example.rowch.database.Phrase;
import java.util.List;

public class PhraseAdapter extends RecyclerView.Adapter<PhraseAdapter.VH> {
    public interface OnPlay { void onPlay(Phrase p); }

    private final List<Phrase> items;
    private final String dialect;
    private final OnPlay listener;

    public PhraseAdapter(List<Phrase> items, String dialect, OnPlay listener) {
        this.items = items;
        this.dialect = dialect;
        this.listener = listener;
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView category, english, urdu, balochi, play;
        VH(View v) {
            super(v);
            category = v.findViewById(R.id.tvCategory);
            english = v.findViewById(R.id.tvEnglish);
            urdu = v.findViewById(R.id.tvUrdu);
            balochi = v.findViewById(R.id.tvBalochi);
            play = v.findViewById(R.id.btnPlay);
        }
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_phrase, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Phrase p = items.get(position);
        h.category.setText(p.category);
        h.english.setText(p.english);
        h.urdu.setText(p.urdu);

        String balochi = "Suleimani".equals(dialect) ? p.suleimani : p.makrani;
        if (balochi == null || balochi.isEmpty()) {
            h.balochi.setText(dialect + " Balochi: verified translation coming soon");
        } else {
            h.balochi.setText(balochi);
        }
        h.play.setOnClickListener(v -> listener.onPlay(p));
    }

    @Override
    public int getItemCount() { return items.size(); }
}
