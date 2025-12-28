package TransportSystem;

public class BusTicket extends Transport implements BusTicketInterface{


    public void bookTicket(int km){
        int fare = km * 2;
        setFare(fare);
        System.out.print("Fare:");
        System.out.println(fare);
    }
    public void selectWindowSeat(){
        System.out.println("Window Seat Selected");
    }


}
