package com.example.myapplication;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class addNote extends AppCompatActivity {
    Button back;
    Button addNote;
    EditText title,content;
    TextView showNote;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        back = findViewById(R.id.Back);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println("button clicked");
                Intent main = new Intent(getApplicationContext(),MainActivity.class);
                startActivity(main);
            }
        });

        addNote = findViewById(R.id.addNote);
        title = findViewById(R.id.noteTitle);
        content = findViewById(R.id.noteContent);
        showNote = findViewById(R.id.textView2);

        addNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String mTitle = title.getText().toString();
                String mTextContent = content.getText().toString();

                TextNote textnote1 = new TextNote();
                textnote1.title = mTitle;
                        textnote1.content  = mTextContent;
                        textnote1.createDate = "29-04-2026";

                       String displayText = textnote1.getTitle() +"\n"+ textnote1.getContent();
                       showNote.setText(displayText);
            }
        });
    }
}