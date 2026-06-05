import Models.Room;
import Models.Flat;
import Models.Villa;
import Models.AccommodationUnit;

import java.util.ArrayList;

public class OOPDemo {

    public static void main(String[] args) {

        // POLYMORPHISM + INHERITANCE
        AccommodationUnit room =
                new Room(1, "Room A-101", 2, 1);

        AccommodationUnit flat =
                new Flat(2, "Flat B-302", 5, 3);

        AccommodationUnit villa =
                new Villa(3, "Villa HV-2", 5, 4);

        // ARRAYLIST
        ArrayList<AccommodationUnit> units =
                new ArrayList<>();

        units.add(room);
        units.add(flat);
        units.add(villa);

        System.out.println("===== OOP DEMONSTRATION =====\n");

        // POLYMORPHISM IN ACTION
        for(AccommodationUnit unit : units) {

            unit.displayInfo();
        }
    }
}