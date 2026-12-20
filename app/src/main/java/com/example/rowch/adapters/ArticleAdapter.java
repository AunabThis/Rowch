package com.example.rowch.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rowch.R;
import com.example.rowch.database.Article;
import java.util.List;

public class ArticleAdapter extends RecyclerView.Adapter<ArticleAdapter.VH> {

    public interface OnArticleClick { void onClick(Article a); }

    private final List<Article> items;
    private final OnArticleClick listener;

    public ArticleAdapter(List<Article> items, OnArticleClick listener) {
        this.items = items;
        this.listener = listener;
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView emoji, category, title, summary;
        VH(View v) {
            super(v);
            emoji = v.findViewById(R.id.tvEmoji);
            category = v.findViewById(R.id.tvCategory);
            title = v.findViewById(R.id.tvTitle);
            summary = v.findViewById(R.id.tvSummary);
        }
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_article, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Article a = items.get(position);
        h.emoji.setText(a.emoji);
        h.category.setText(a.category);
        h.title.setText(a.title);
        h.summary.setText(a.summary);
        h.itemView.setOnClickListener(v -> listener.onClick(a));
    }

    @Override
    public int getItemCount() { return items.size(); }
}
