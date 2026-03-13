package com.example.communityapp;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText title, detail;
    Button save, load;
    TextView show;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        title = findViewById(R.id.title);
        detail = findViewById(R.id.detail);
        save = findViewById(R.id.save);
        load = findViewById(R.id.load);
        show = findViewById(R.id.show);

        save.setOnClickListener(v -> {

            ContentValues values = new ContentValues();
            values.put("title", title.getText().toString());
            values.put("detail", detail.getText().toString());

            getContentResolver().insert(NewsProvider.CONTENT_URI, values);
        });

        load.setOnClickListener(v -> {

            Cursor cursor = getContentResolver().query(
                    NewsProvider.CONTENT_URI,
                    null, null, null, null);

            String data = "";

            while (cursor.moveToNext()) {

                data += cursor.getString(1) + "\n";
                data += cursor.getString(2) + "\n\n";

            }

            show.setText(data);
        });
    }
}