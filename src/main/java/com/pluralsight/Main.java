package com.pluralsight;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Asset> myAssets = new ArrayList<>();

        myAssets.add(new House("My house", "01/10/2020", 250000,
                "123 Main Street", 1, 1800, 5000));

        myAssets.add(new House("Vacation home", "06/15/2022", 180000,
                "55 Lake Road", 2, 1400, 4000));

        myAssets.add(new Vehicle("My car", "03/20/2021", 28000,
                "Toyota Camry", 2021, 85000));

        myAssets.add(new Vehicle("Tom's truck", "08/05/2015", 35000,
                "Ford F-150", 2015, 130000));

        for (Asset asset : myAssets) {
            String message = "";

            if (asset instanceof House) {
                House house = (House) asset;
                message = "House at " + house.getAddress();
            } else if (asset instanceof Vehicle) {
                Vehicle vehicle = (Vehicle) asset;
                message = "Vehicle: " + vehicle.getYear() + " " + vehicle.getMakeModel();
            }

            System.out.println("--------------------------------");
            System.out.println("Description: " + asset.getDescription());
            System.out.println("Date Acquired: " + asset.getDateAcquired());
            System.out.println("Original Cost: $" + asset.getOriginalCost());
            System.out.println("Current Value: $" + asset.getValue());
            System.out.println(message);
        }
    }
}