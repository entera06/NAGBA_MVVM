package com.nagba_mvvm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.List;

public class CarViewModel extends ViewModel {
    private static List<CarPart> garageList = new ArrayList<>();
    private static MutableLiveData<List<CarPart>> wishlist = new MutableLiveData<>(new ArrayList<>());

    public void addCar(CarPart car) {
        garageList.add(car);
        wishlist.setValue(new ArrayList<>(garageList));
    }

    public void removeCar(CarPart car) {
        garageList.remove(car);
        wishlist.setValue(new ArrayList<>(garageList));
    }

    public LiveData<List<CarPart>> getWishlistData() { return wishlist; }

    public List<CarPart> getCarStock() {
        List<CarPart> cars = new ArrayList<>();
        cars.add(new CarPart("Supra MK5", "Toyota", "P5.2M", R.drawable.car1));
        cars.add(new CarPart("Skyline R34", "Nissan", "P8.0M", R.drawable.car2));
        cars.add(new CarPart("Mustang GT", "Ford", "P4.5M", R.drawable.car3));
        cars.add(new CarPart("Civic Type R", "Honda", "P3.9M", R.drawable.car4));
        cars.add(new CarPart("Lancer Evo X", "Mitsubishi", "P2.8M", R.drawable.car5));
        cars.add(new CarPart("WRX STI", "Subaru", "P3.2M", R.drawable.car6));
        cars.add(new CarPart("Challenger SRT", "Dodge", "P5.5M", R.drawable.car7));
        cars.add(new CarPart("911 GT3", "Porsche", "P12M", R.drawable.car8));
        return cars;
    }
}