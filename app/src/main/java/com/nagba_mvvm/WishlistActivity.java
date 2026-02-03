package com.nagba_mvvm;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class WishlistActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wishlist);

        RecyclerView rv = findViewById(R.id.wishlistRecyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));

        CarViewModel vm = new ViewModelProvider(this).get(CarViewModel.class);
        vm.getWishlistData().observe(this, items -> {
            rv.setAdapter(new CarAdapter(items, true));
        });
    }
}