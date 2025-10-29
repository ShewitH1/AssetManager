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
        for(Asset asset : asset_object){
            System.out.println("---------------------------------");
            System.out.println("Description: " + asset.getDescription());
            System.out.println("Date acquired: " + asset.getDateAcquired());
            System.out.println("Original Cost: " + asset.getOriginalCost());

            //is this asset *actually* a House object in memory
            if(asset instanceof House){ //true
                //if this is safe, cast it to a cast
                House house = (House) asset; //this is coverting the 'Asset' reference (asset) into a House reference
                System.out.println("Address: " + house.getAddress());
            } else if (asset instanceof Vehicle) {
                Vehicle vehicle = (Vehicle) asset;
                System.out.println("Year: " + vehicle.getYear());
                System.out.println("Make/Model: " + vehicle.getMakeModel());
            }


        }



    }
}