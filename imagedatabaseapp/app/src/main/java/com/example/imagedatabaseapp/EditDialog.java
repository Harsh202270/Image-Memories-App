package com.example.imagedatabaseapp;

import android.app.Activity;
import android.app.Dialog;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;

public class EditDialog extends Dialog {

    private DatabaseHelper db;
    private ImageModel model;
    private ImageAdapter adapter;
    private Activity activity;
    private String selectedPath;

    public EditDialog(Activity activity, DatabaseHelper db, ImageModel model, ImageAdapter adapter) {
        super(activity);
        setContentView(R.layout.dialog_edit);
        this.db = db;
        this.model = model;
        this.adapter = adapter;
        this.activity = activity;

        ImageView editImage = findViewById(R.id.editImage);
        EditText editName = findViewById(R.id.editName);
        Button btnUpdate = findViewById(R.id.btnUpdate);
        ImageButton btnDownload = findViewById(R.id.btnDownload);

        File file = new File(model.getPath());
        if (file.exists()) editImage.setImageURI(Uri.fromFile(file));
        editName.setText(model.getName());
        selectedPath = model.getPath();

        btnDownload.setOnClickListener(v -> downloadImage(file, model.getName()));

        btnUpdate.setOnClickListener(v -> {
            String newName = editName.getText().toString();
            db.updateData(model.getId(), newName, selectedPath);
            adapter.refreshList(db.getAllData());
            dismiss();
        });
    }

    private void downloadImage(File file, String name) {
        try {
            Bitmap bitmap = BitmapFactory.decodeStream(new FileInputStream(file));
            ContentValues values = new ContentValues();
            values.put(MediaStore.Images.Media.DISPLAY_NAME, name + ".jpg");
            values.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");
            values.put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/ImageApp");
            Uri uri = activity.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
            OutputStream outputStream = activity.getContentResolver().openOutputStream(uri);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream);
            outputStream.close();
            Toast.makeText(activity, "Image downloaded!", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(activity, "Download failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
