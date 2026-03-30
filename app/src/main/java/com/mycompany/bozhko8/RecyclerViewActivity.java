package com.mycompany.bozhko8;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RecyclerViewActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_view);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        List<Product> products = new ArrayList<>();
        products.add(new Product("Яблоки", "Фрукты", 150, "🍎"));
        products.add(new Product("Бананы", "Фрукты", 120, "🍌"));
        products.add(new Product("Апельсины", "Фрукты", 180, "🍊"));
        products.add(new Product("Помидоры", "Овощи", 90, "🍅"));
        products.add(new Product("Огурцы", "Овощи", 80, "🥒"));
        products.add(new Product("Клубника", "Ягоды", 250, "🍓"));
        products.add(new Product("Малина", "Ягоды", 200, "🍇"));
        products.add(new Product("Сок яблочный", "Напитки", 100, "🧃"));

        ProductAdapter adapter = new ProductAdapter(products);
        recyclerView.setAdapter(adapter);
    }
}