package com.example.rowch.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rowch.R;
import com.example.rowch.adapters.ArticleAdapter;
import com.example.rowch.database.AppDatabase;
import com.example.rowch.database.Article;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.List;

public class LibraryFragment extends Fragment {

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_library, container, false);

        List<Article> articles = AppDatabase.get(requireContext()).articleDao().getAll();
        RecyclerView rv = v.findViewById(R.id.rvArticles);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        rv.setAdapter(new ArticleAdapter(articles, this::showArticle));
        return v;
    }

    private void showArticle(Article a) {
        BottomSheetDialog dialog = new BottomSheetDialog(requireContext());
        View sheet = getLayoutInflater().inflate(R.layout.item_sheet, null);
        ((TextView) sheet.findViewById(R.id.tvSheetEmoji)).setText(a.emoji);
        ((TextView) sheet.findViewById(R.id.tvSheetTitle)).setText(a.title);
        ((TextView) sheet.findViewById(R.id.tvSheetBody)).setText(a.body);
        dialog.setContentView(sheet);
        dialog.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);
        dialog.show();
    }
}
