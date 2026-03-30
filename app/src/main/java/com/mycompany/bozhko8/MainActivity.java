package com.mycompany.bozhko8;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.categoriesListView);
        String[] categories = {"🍎 Фрукты", "🥕 Овощи", "🍓 Ягоды", "🥤 Напитки"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, categories);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("category", categories[position]);
            intent.putExtra("position", position);
            startActivity(intent);
        });

        Button btnRecycler = findViewById(R.id.btnRecycler);
        Button btnScroll = findViewById(R.id.btnScroll);
        Button btnSpinner = findViewById(R.id.btnSpinner);
        // Button btnNavigation = findViewById(R.id.btnNavigation);  // ЗАКОММЕНТИРОВАНО - нет такого класса

        btnRecycler.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, RecyclerViewActivity.class)));

        btnScroll.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ScrollViewActivity.class)));

        btnSpinner.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SpinnerActivity.class)));

        // btnNavigation.setOnClickListener(v ->   // ЗАКОММЕНТИРОВАНО
        //     startActivity(new Intent(MainActivity.this, MainActivityNavigation.class)));
    }
}