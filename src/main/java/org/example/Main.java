package org.example;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ArrayList<Asset> myAssets = new ArrayList<>();

        House house1 = new House("My House", "2020-05-10", 250000,
                "123 Main St", 1, 2200, 8000
        );

        House house2 = new House("Vacation Home", "2021-08-15", 180000,
                "456 Tropical Ave", 2, 1600, 6000
        );

        // Vehicles
        Vehicle vehicle1 = new Vehicle("Tom's Truck", "2019-03-01",
                35000, "Ford F-150", 7, 120000);

        Vehicle vehicle2 = new Vehicle("My Car", "2022-07-20", 28000,
                "Toyota Tacoma", 4, 190000);

        myAssets.add(house1);
        myAssets.add(house2);
        myAssets.add(vehicle1);
        myAssets.add(vehicle2);

        for (Asset asset: myAssets){

            System.out.println("\n================================");

            System.out.println("Description: " + asset.getDescription());
            System.out.println("Date Acquired: " + asset.getDateAcquired());
            System.out.println("Original Cost: $" + asset.getOriginalCost());
            System.out.printf("Current Value: $%.2f\n", asset.getValue());

            if (asset instanceof House house){

                System.out.println("Address: "
                        + house.getAddress());

            }
            else if (asset instanceof Vehicle vehicle) {

                System.out.println("Vehicle: "
                        + vehicle.getMakeModel());
            }
            System.out.println("================================\n");
        }
    }
}