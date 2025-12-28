package TransportSystem;

public class Main {
    public static void main(String[] args){

Traveller traveller= new Traveller();
Traveller traveller1= new Traveller();
BusTicket busTicket= new BusTicket();
TrainTicket trainTicket = new TrainTicket();

//traveller.setTicketId(7);
traveller.setDistance(100);
traveller.setTransportType("BUS");
busTicket.setFare(traveller.getDistance());
//busTicket.setTicketId(traveller.getTicketId());

if(traveller.getTransportType()=="BUS"){
    System.out.println("===== TRAVELLER 1: BUS =====");
    System.out.println( "Ticket Booked");
    busTicket.bookTicket(busTicket.getFare());
    busTicket.selectWindowSeat();
    busTicket.cancelTicket();
}
  //      traveller1.setTicketId(7);
        traveller1.setDistance(100);
        traveller1.setTransportType("TRAIN");
        trainTicket.setFare(traveller1.getDistance());
    //    trainTicket.setTicketId(traveller1.getTicketId());

        if(traveller1.getTransportType()=="TRAIN"){
            System.out.println("===== TRAVELLER 2: TRAIN =====");
            System.out.println( "Ticket Booked");
            trainTicket.bookTicket(trainTicket.getFare());
            trainTicket.bookSleeper();
            trainTicket.cancelTicket();
        }

    }
}
