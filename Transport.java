package TransportSystem;

public abstract class Transport extends BaseFunctionality implements TransportInterface{

    public void cancelTicket(){
        System.out.println("Ticket Cancelled");
        System.out.println(getFare());
    }
}
