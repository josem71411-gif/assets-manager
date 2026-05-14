package com.pluralsight;
import java.util.ArrayList;
public class Program {



    public static void main(String[] args) {
        ArrayList<Asset> assets = new ArrayList<>();

        //Adding houses
        assets.add(new House(
                "My House",
                "2018-05-10",
                250000,
                "123 Main blvd",
                1,
                2200,
                8000
        ));
        assets.add(new House(
                "Vacation Home",
                "2020-08-15",
                180000,
                "456 Beach Ave",
                2,
                1600,
                5000
        ));

        //Adding the Vehicles
        assets.add(new Vehicle(
                "Edgars Truck",
                "2005-05-20",
                400000,
                "Ford F-150",
                2005,
                400000
        ));

        assets.add(new Vehicle(
                "Family of 9 Car"
                "2014-11-02",
                24000,
                "Honda Odyssey"
                2014,
                12000
        ));

        //Looping through assets

    }
}
