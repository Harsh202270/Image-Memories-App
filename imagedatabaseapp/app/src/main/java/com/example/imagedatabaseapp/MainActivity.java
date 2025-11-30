package com.example.imagedatabaseapp;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ImageView imageView;
    EditText nameInput;
    Button btnSelect, btnSave;
    RecyclerView recyclerView;
    DatabaseHelper db;
    ArrayList<ImageModel> list;
    ImageAdapter adapter;
    String imagePath = null;

    ActivityResultLauncher<Intent> imagePickerLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);
        nameInput = findViewById(R.id.nameInput);
        btnSelect = findViewById(R.id.btnSelect);
        btnSave = findViewById(R.id.btnSave);
        recyclerView = findViewById(R.id.recyclerView);

        db = new DatabaseHelper(this);
        list = db.getAllData();

        adapter = new ImageAdapter(this, list, db);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        imagePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Uri uri = result.getData().getData();
                        try {
                            InputStream inputStream = getContentResolver().openInputStream(uri);
                            File file = new File(getFilesDir(), System.currentTimeMillis() + ".jpg");
                            FileOutputStream outputStream = new FileOutputStream(file);
                            byte[] buffer = new byte[1024];
                            int len;
                            while ((len = inputStream.read(buffer)) > 0) {
                                outputStream.write(buffer, 0, len);
                            }
                            inputStream.close();
                            outputStream.close();
                            imagePath = file.getAbsolutePath();
                            imageView.setImageURI(Uri.fromFile(file));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });

        btnSelect.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("image/*");
            imagePickerLauncher.launch(intent);
        });

        btnSave.setOnClickListener(v -> saveImageData());

        ActivityCompat.requestPermissions(this, new String[]{
                Manifest.permission.READ_EXTERNAL_STORAGE,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
        }, 1);
    }

    private void saveImageData() {
        String name = nameInput.getText().toString().trim();
        if (name.isEmpty() || imagePath == null) {
            Toast.makeText(this, "Enter name & select image", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean inserted = db.insertData(name, imagePath);
        if (inserted) {
            Toast.makeText(this, "Saved successfully!", Toast.LENGTH_SHORT).show();
            nameInput.setText("");
            imageView.setImageResource(android.R.color.transparent);
            imagePath = null;
            adapter.refreshList(db.getAllData());
        } else {
            Toast.makeText(this, "Error saving image", Toast.LENGTH_SHORT).show();
        }
    }
}
