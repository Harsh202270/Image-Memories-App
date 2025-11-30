package com.example.imagedatabaseapp;

public class DataItem {
    private int id;
    private String text;
    private byte[] image;

    public DataItem(int id, String text, byte[] image) {
        this.id = id;
        this.text = text;
        this.image = image;
    }

    public int getId() { return id; }
    public String getText() { return text; }
    public byte[] getImage() { return image; }
}
