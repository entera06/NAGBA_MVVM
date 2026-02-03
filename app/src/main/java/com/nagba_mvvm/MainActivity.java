package com.nagba_mvvm;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private CarAdapter adapter;
    private List<CarPart> fullList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Setup RecyclerView
        RecyclerView rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));

        // 2. Kunin ang Data mula sa ViewModel
        CarViewModel vm = new CarViewModel();
        fullList = vm.getCarStock();

        // 3. Setup Adapter (false dahil hindi ito wishlist screen)
        adapter = new CarAdapter(fullList, false);
        rv.setAdapter(adapter);

        // 4. Setup Search Bar Logic
        SearchView searchView = findViewById(R.id.searchView);
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filter(newText);
                return true;
            }
        });

        // 5. Button papuntang Garage/Wishlist
        FloatingActionButton fab = findViewById(R.id.btnGoToWishlist);
        fab.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, WishlistActivity.class);
            startActivity(intent);
        });
    }

    // FEATURE: Filter logic na nagpapakita ng presyo kapag may tinype
    private void filter(String text) {
        List<CarPart> filteredList = new ArrayList<>();

        if (text.isEmpty()) {
            // Kapag walang tinype, ipakita ang lahat pero tago ang presyo (false)
            adapter.filterList(fullList, false);
        } else {
            // I-check ang bawat kotse kung match sa tinype
            for (CarPart item : fullList) {
                if (item.getModel().toLowerCase().contains(text.toLowerCase())) {
                    filteredList.add(item);
                }
            }
            // Ipakita ang resulta at ilabas ang presyo (true)
            adapter.filterList(filteredList, true);
        }
    }
}