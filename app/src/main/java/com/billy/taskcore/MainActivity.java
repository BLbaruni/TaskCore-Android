package com.billy.taskcore;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText taskInput;
    private Button addTaskButton;
    private RecyclerView taskRecyclerView;

    private TaskDatabase database;
    private TaskDao taskDao;
    private TaskAdapter taskAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        taskInput = findViewById(R.id.taskInput);
        addTaskButton = findViewById(R.id.addTaskButton);
        taskRecyclerView = findViewById(R.id.taskRecyclerView);

        database = TaskDatabase.getInstance(this);
        taskDao = database.taskDao();

        List<Task> tasks = taskDao.getAllTasks();
        taskAdapter = new TaskAdapter(tasks, taskDao);

        taskRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        taskRecyclerView.setAdapter(taskAdapter);

        addTaskButton.setOnClickListener(v -> {
            String text = taskInput.getText().toString().trim();
            if (!text.isEmpty()) {
                Task task = new Task(text);
                taskDao.insert(task);
                tasks.add(task);
                taskAdapter.notifyItemInserted(tasks.size() - 1);
                taskInput.setText("");
            }
        });
    }
}

