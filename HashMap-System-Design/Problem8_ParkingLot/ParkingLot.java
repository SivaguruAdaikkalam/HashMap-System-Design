import java.util.*;

public class ParkingLot {

    String[] spots = new String[500];

    public int parkVehicle(String plate){

        int index = Math.abs(plate.hashCode()) % 500;

        while(spots[index] != null){

            index = (index + 1) % 500;
        }

        spots[index] = plate;

        return index;
    }

    public static void main(String[] args){

        ParkingLot lot = new ParkingLot();

        System.out.println("Spot: "+lot.parkVehicle("ABC123"));
    }
}