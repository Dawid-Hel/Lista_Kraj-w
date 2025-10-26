package com.example.listakrajow;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView countryRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        countryRecyclerView = findViewById(R.id.countryRecyclerView);

        List<Lista_krajow> country = new ArrayList<>();
        country.add(new Lista_krajow("Polska"));
        country.add(new Lista_krajow("Ukraina"));
        country.add(new Lista_krajow("Rosja"));

        countryAdapter adapter = new countryAdapter(country);

        countryRecyclerView.setAdapter(adapter);
        countryRecyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}