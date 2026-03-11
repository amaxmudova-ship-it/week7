public class FlightSeat extends Seat{
    private double fare;
    public FlightSeat(String seatNumber, SeatClass _class, SeatType type, double fare){
        super(seatNumber,_class,type);
        this.fare=fare;
    }
    public double getFare(){
        return fare;
    }
}
