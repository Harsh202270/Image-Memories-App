package com.example.imagedatabaseapp;

import android.app.Activity;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.io.File;
import java.util.ArrayList;

public class ImageAdapter extends RecyclerView.Adapter<ImageAdapter.ViewHolder> {

    private ArrayList<ImageModel> list;
    private Activity activity;
    private DatabaseHelper db;

    public ImageAdapter(Activity activity, ArrayList<ImageModel> list, DatabaseHelper db) {
        this.activity = activity;
        this.list = list;
        this.db = db;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_image, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        ImageModel model = list.get(position);
        holder.textView.setText(model.getName());
        File file = new File(model.getPath());
        if (file.exists()) {
            holder.imageView.setImageURI(Uri.fromFile(file));
        }

        holder.btnEdit.setOnClickListener(v -> new EditDialog(activity, db, model, this).show());
        holder.btnDelete.setOnClickListener(v -> {
            db.deleteData(model.getId());
            list.remove(position);
            notifyItemRemoved(position);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public void refreshList(ArrayList<ImageModel> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView textView;
        Button btnEdit, btnDelete;

        public ViewHolder(View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageViewItem);
            textView = itemView.findViewById(R.id.textViewName);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
