package h2;

public class H2_Main {
    public static void main(String[] args) {

        Bus busA = new Bus();
        Bus busB = new Bus();

        Passenger anna  = new Passenger("Anna", 2, true);
        Passenger ben   = new Passenger("Ben", 1, false);
        Passenger clara = new Passenger("Clara", 3, true);

        busA.enterBus(anna);
        busA.enterBus(ben);
        busA.enterBus(clara);

        busA.nextStop();
        busA.findPassengersWithoutTickets();
        busA.transferPassengers(busB, new String[]{"Anna", "Clara"});
    }
}
