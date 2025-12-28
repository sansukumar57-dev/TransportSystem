package TransportSystem;

public abstract class BaseFunctionality implements BasefunctionalityInterface {
    private int ticketId, fare;

    public int getTicketId() {
        return this.ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public int getFare() {
        return this.fare;
    }

    public void setFare(int fare) {
        this.fare = fare;
    }
}
