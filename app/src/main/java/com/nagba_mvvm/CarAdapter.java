package com.nagba_mvvm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CarAdapter extends RecyclerView.Adapter<CarAdapter.CarViewHolder> {
    private List<CarPart> list;
    private boolean isWishlist;
    private boolean isSearching = false;

    public CarAdapter(List<CarPart> list, boolean isWishlist) {
        this.list = list;
        this.isWishlist = isWishlist;
    }

    // Mahalaga ito para sa search logic ni Nagba
    public void filterList(List<CarPart> filteredList, boolean searching) {
        this.list = filteredList;
        this.isSearching = searching;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_car, parent, false);
        return new CarViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull CarViewHolder holder, int position) {
        CarPart car = list.get(position);
        holder.model.setText(car.getModel());
        holder.img.setImageResource(car.getImg());

        CarViewModel vm = new CarViewModel();

        if (isWishlist) {
            // SCREEN: NAGBA GARAGE (Wishlist)
            // Dito, laging kita ang presyo at remove button
            holder.price.setVisibility(View.VISIBLE);
            holder.price.setText(car.getPrice());
            holder.btn.setVisibility(View.VISIBLE);
            holder.btn.setText("REMOVE");
            holder.btn.setOnClickListener(v -> vm.removeCar(car));
        } else {
            // SCREEN: HOME (Main Activity)
            if (isSearching) {
                // Lalabas lang ang Price at Save Button kapag nagta-type sa Search Bar
                holder.price.setVisibility(View.VISIBLE);
                holder.price.setText(car.getPrice());
                holder.btn.setVisibility(View.VISIBLE);
                holder.btn.setText("SAVE");
                holder.btn.setOnClickListener(v -> vm.addCar(car));
            } else {
                // DEFAULT STATE: Pangalan at Picture lang ang kita
                holder.price.setVisibility(View.GONE);
                holder.btn.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class CarViewHolder extends RecyclerView.ViewHolder {
        TextView model, price;
        ImageView img;
        Button btn;

        public CarViewHolder(View v) {
            super(v);
            model = v.findViewById(R.id.carModel);
            price = v.findViewById(R.id.carPrice);
            img = v.findViewById(R.id.carThumb);
            btn = v.findViewById(R.id.btnManage);
        }
    }
}