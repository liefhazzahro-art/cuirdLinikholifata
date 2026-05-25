package com.example.cruid02;
public class Task {
    private int id;
    private String title;
    private String description;

    // Konstruktor untuk Tambah Data (Tanpa ID karena Auto Increment)
    public Task(String title, String description) {
        this.title = title;
        this.description = description;
    }

    // Konstruktor untuk Ambil/Edit Data (Dengan ID)
    public Task(int id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    // Getter dan Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

}

