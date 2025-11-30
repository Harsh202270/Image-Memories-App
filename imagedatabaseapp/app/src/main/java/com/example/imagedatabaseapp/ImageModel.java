package com.example.imagedatabaseapp;

public class ImageModel {
    int id;
    String name;
    String path;

    public ImageModel(int id, String name, String path) {
        this.id = id;
        this.name = name;
        this.path = path;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPath() {
        return path;
    }
}
