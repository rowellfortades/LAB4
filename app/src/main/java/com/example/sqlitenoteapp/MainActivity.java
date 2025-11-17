package com.example.sqlitenoteapp;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;
    private EditText etTitle, etContent;
    private Button btnSave, btnDeleteAll;  // Added btnDeleteAll
    private ListView listNotes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etTitle = findViewById(R.id.et_title);
        etContent = findViewById(R.id.et_content);
        btnSave = findViewById(R.id.btn_save);
        btnDeleteAll = findViewById(R.id.btn_delete_all);  // Added reference
        listNotes = findViewById(R.id.list_notes);

        dbHelper = new DatabaseHelper(this);

        btnSave.setOnClickListener(v -> saveNote());
        btnDeleteAll.setOnClickListener(v -> deleteAllNotes());  // Added listener
        loadNotes();
    }

    private void saveNote() {
        String title = etTitle.getText().toString().trim();
        String content = etContent.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(this, "Please enter a title", Toast.LENGTH_SHORT).show();
            return;
        }

        long id = dbHelper.insertNote(title, content);
        if (id != -1) {
            Toast.makeText(this, "Note saved!", Toast.LENGTH_SHORT).show();
            etTitle.setText("");
            etContent.setText("");
            loadNotes();
        } else {
            Toast.makeText(this, "Failed to save note", Toast.LENGTH_SHORT).show();
        }
    }

    // New: Method to delete all notes
    private void deleteAllNotes() {
        int rowsDeleted = dbHelper.deleteAllNotes();
        if (rowsDeleted > 0) {
            Toast.makeText(this, "All notes deleted!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "No notes to delete", Toast.LENGTH_SHORT).show();
        }
        loadNotes();  // Refresh the list
    }

    private void loadNotes() {
        List<String> notes = dbHelper.getAllNotes();
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, notes);
        listNotes.setAdapter(adapter);
    }
}