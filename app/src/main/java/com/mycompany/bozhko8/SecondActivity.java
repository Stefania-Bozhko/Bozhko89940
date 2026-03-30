package com.mycompany.bozhko8;

import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;

public class SecondActivity extends AppCompatActivity {
    private ListView listView;
    private EditText input;
    private Button addBtn, deleteBtn;
    private TextView selectedInfo;
    private ArrayAdapter<String> adapter;
    private int categoryPosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        String category = getIntent().getStringExtra("category");
        categoryPosition = getIntent().getIntExtra("position", 0);

        TextView title = findViewById(R.id.categoryTitle);
        title.setText(category);

        listView = findViewById(R.id.productsListView);
        input = findViewById(R.id.productInput);
        addBtn = findViewById(R.id.addButton);
        deleteBtn = findViewById(R.id.deleteButton);
        selectedInfo = findViewById(R.id.selectedInfo);

        String[] productsArray = getProducts();
        ArrayList<String> products = new ArrayList<>(Arrays.asList(productsArray));

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_multiple_choice, products);
        listView.setAdapter(adapter);
        listView.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);

        addBtn.setOnClickListener(v -> {
            String newProduct = input.getText().toString().trim();
            if (!newProduct.isEmpty()) {
                adapter.add(newProduct);
                input.setText("");
                Toast.makeText(this, "Добавлено: " + newProduct, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Введите название!", Toast.LENGTH_SHORT).show();
            }
        });

        deleteBtn.setOnClickListener(v -> {
            SparseBooleanArray checked = listView.getCheckedItemPositions();
            int count = 0;
            for (int i = checked.size() - 1; i >= 0; i--) {
                if (checked.valueAt(i)) {
                    int position = checked.keyAt(i);
                    adapter.remove(adapter.getItem(position));
                    count++;
                }
            }
            listView.clearChoices();
            adapter.notifyDataSetChanged();
            selectedInfo.setText("Выбрано: 0");
            Toast.makeText(this, "Удалено: " + count + " элементов", Toast.LENGTH_SHORT).show();
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            int selectedCount = listView.getCheckedItemCount();
            selectedInfo.setText("Выбрано: " + selectedCount + " элементов");
        });
    }

    private String[] getProducts() {
        switch (categoryPosition) {
            case 0: return getResources().getStringArray(R.array.fruits);
            case 1: return getResources().getStringArray(R.array.vegetables);
            case 2: return getResources().getStringArray(R.array.berries);
            case 3: return getResources().getStringArray(R.array.drinks);
            default: return new String[]{};
        }
    }
}