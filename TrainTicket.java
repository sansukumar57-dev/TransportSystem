package TransportSystem;

public class TrainTicket extends Transport implements TrainTicketInterface{


    public void bookTicket(int km){
        int fare = km * 3;
        setFare(fare);
        System.out.print("Fare:");
        System.out.println(fare);
    }

    public void bookSleeper(){
        System.out.println("Sleeper Berth Booked");
    }
}
