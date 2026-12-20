package com.example.rowch.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rowch.R;
import com.example.rowch.adapters.PhraseAdapter;
import com.example.rowch.database.AppDatabase;
import com.example.rowch.database.Phrase;
import java.util.List;

public class TranslateFragment extends Fragment {

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_translate, container, false);

        String dialect = requireContext().getSharedPreferences("aghosh", Context.MODE_PRIVATE)
                .getString("dialect", "Makrani");
        ((TextView) v.findViewById(R.id.tvSub))
                .setText("✔ Saved offline · English, Urdu and " + dialect + " Balochi");

        List<Phrase> phrases = AppDatabase.get(requireContext()).phraseDao().getAll();
        RecyclerView rv = v.findViewById(R.id.rvPhrases);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        rv.setAdapter(new PhraseAdapter(phrases, dialect, p ->
                Toast.makeText(getContext(),
                        "🔊 Recorded audio plays here (works offline)", Toast.LENGTH_SHORT).show()));
        return v;
    }
}
