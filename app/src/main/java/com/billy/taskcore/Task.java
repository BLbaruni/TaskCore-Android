package com.billy.taskcore;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Task {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String title;
    public boolean completed;

    public Task(String title) {
        this.title = title;
        this.completed = false;
    }
}

