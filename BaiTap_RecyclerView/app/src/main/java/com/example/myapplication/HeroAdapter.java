package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.myapplication.Model.Hero;

import java.util.ArrayList;

public class HeroAdapter extends RecyclerView.Adapter<HeroAdapter.ViewHolder> {

    private final Context mContext;
    private final ArrayList<Hero> mHeros;
    private OnItemClickListener listener;

    // Giao diện callback khi click item
    public interface OnItemClickListener {
        void onItemClick(Hero hero);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public HeroAdapter(Context context, ArrayList<Hero> heros) {
        this.mContext = context;
        this.mHeros = heros;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgHero;
        TextView tvHeroName, tvDesc;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgHero = itemView.findViewById(R.id.imgHero);
            tvHeroName = itemView.findViewById(R.id.tvName);
            tvDesc = itemView.findViewById(R.id.tvDesc);
        }
    }

    @NonNull
    @Override
    public HeroAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View heroView = LayoutInflater.from(mContext)
                .inflate(R.layout.custom_row, parent, false);
        return new ViewHolder(heroView);
    }

    @Override
    public void onBindViewHolder(@NonNull HeroAdapter.ViewHolder holder, int position) {
        Hero hero = mHeros.get(position);

        holder.tvHeroName.setText(hero.getName());
        holder.tvDesc.setText(hero.getDescription()); // 🟢 Hiển thị mô tả

        Glide.with(mContext)
                .load(hero.getImage())
                .centerCrop()
                .into(holder.imgHero);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(hero);
            } else {
                Toast.makeText(mContext, "Clicked: " + hero.getName(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return mHeros != null ? mHeros.size() : 0;
    }
}
