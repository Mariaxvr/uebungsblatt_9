package h2;

import java.util.ArrayList;
import java.util.Iterator;

public class Bus {
    private ArrayList<Passenger> passengers;

    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    private void exitBus() {
        Iterator<Passenger> it = passengers.iterator();
        while (it.hasNext()) {
            Passenger p = it.next();
            if (p.getVisited() == p.getPlanned()) {
                it.remove();
            }
        }
    }

    public void nextStop(Passenger[] boarding) {
        for (Passenger p : passengers) {
            p.visitNextStop();
        }
        exitBus();

        if (boarding != null) {
            for (Passenger p : boarding) {
                passengers.add(p);
            }
        }
    }

    public void nextStop() {
        nextStop(null);
    }

    public ArrayList<Passenger> findPassengersWithoutTickets() {
        ArrayList<Passenger> removed = new ArrayList<>();
        Iterator<Passenger> it = passengers.iterator();
        while (it.hasNext()) {
            Passenger p = it.next();
            if (!p.hasTicket()) {
                removed.add(p);
                it.remove();
            }
        }
        return removed;
    }

    public void transferPassengers(Bus otherBus, String[] passengerNames) {
        for (String name : passengerNames) {
            Iterator<Passenger> it = passengers.iterator();
            while (it.hasNext()) {
                Passenger p = it.next();
                if (p.getName().equals(name)) {
                    otherBus.enterBus(p);
                    it.remove();
                    break;
                }
            }
        }
    }
}
