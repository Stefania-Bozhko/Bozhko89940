package com.mycompany.bozhko8;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ScrollViewActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scroll_view);

        EditText comment = findViewById(R.id.commentInput);
        Button submit = findViewById(R.id.submitButton);

        submit.setOnClickListener(v -> {
            String text = comment.getText().toString().trim();
            if (!text.isEmpty()) {
                Toast.makeText(this, "Комментарий отправлен: " + text, Toast.LENGTH_LONG).show();
                comment.setText("");
            } else {
                Toast.makeText(this, "Введите комментарий!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}