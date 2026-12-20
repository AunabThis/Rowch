package com.example.rowch.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rowch.R;
import com.example.rowch.models.ChatMessage;
import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.VH> {

    private final List<ChatMessage> items;

    public ChatAdapter(List<ChatMessage> items) { this.items = items; }

    static class VH extends RecyclerView.ViewHolder {
        TextView msg;
        VH(View v) {
            super(v);
            msg = v.findViewById(R.id.tvMsg);
        }
    }

    @Override
    public int getItemViewType(int position) {
        return items.get(position).fromUser ? 0 : 1;
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layout = viewType == 0 ? R.layout.item_msg_user : R.layout.item_msg_bot;
        return new VH(LayoutInflater.from(parent.getContext()).inflate(layout, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        h.msg.setText(items.get(position).text);
    }

    @Override
    public int getItemCount() { return items.size(); }
}
