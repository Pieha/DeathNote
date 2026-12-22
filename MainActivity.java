package com.example.project1;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    SQLiteDatabase db;
    EditText idInput, textInput;
    TextView list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        idInput = findViewById(R.id.idInput);
        textInput = findViewById(R.id.textInput);
        list = findViewById(R.id.list);


        db = openOrCreateDatabase("notes.db", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS notes (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT)");


        findViewById(R.id.addButton).setOnClickListener(v -> {
            db.execSQL("INSERT INTO notes (name) VALUES (?)",
                    new Object[]{textInput.getText().toString()});
            show();
        });


        findViewById(R.id.editButton).setOnClickListener(v -> {
            db.execSQL("UPDATE notes SET name = ? WHERE id = ?",
                    new Object[]{textInput.getText().toString(), idInput.getText().toString()});
            show();
        });


        findViewById(R.id.deleteButton).setOnClickListener(v -> {
            db.execSQL("DELETE FROM notes WHERE id = ?",
                    new Object[]{idInput.getText().toString()});
            show();
        });

        show();
    }


    void show() {
        list.setText("");
        Cursor c = db.rawQuery("SELECT * FROM notes", null);
        while (c.moveToNext()) {
            list.append(c.getInt(0) + ". " + c.getString(1) + "\n");
        }
        c.close();
    }
}
