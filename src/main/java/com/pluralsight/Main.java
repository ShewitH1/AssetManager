package com.pluralsight;


import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {


        //create an arraylist of assets of objects
        ArrayList<Asset> asset_object = new ArrayList<>();

        Asset asset_jewel = new Asset("Diamond", "june", 300);

        //load asset - include 2 houses and 2 vehicles
        House house1 = new House("Main house", "2007", 200000, "123 main st", 2, 2300, 100000);
        House house2 = new House("second house", "1807", 30000, "123 second st", 3, 1300, 80000);

        Vehicle v1 = new Vehicle("Honda", "May", 20000, "Honda Accord", 3, 3000 );
        Vehicle v2 = new Vehicle("Camry", "July", 10000, "Toyota Camry", 2, 4000 );

        //House
        asset_object.add(house1);
        asset_object.add(house2);

        //Vehicles
        asset_object.add(v1);
        asset_object.add(v2);

        asset_object.add(asset_jewel);



        System.out.println("House: ");
        for(Asset house_1 : asset_object){
            System.out.println("---------------------------------");
            System.out.println("Description: " + house_1.getDescription());
            System.out.println("Date acquired: " + house_1.getDateAcquired());
            System.out.println("Original Cost: " + house_1.getOriginalCost());

        }



    }
}