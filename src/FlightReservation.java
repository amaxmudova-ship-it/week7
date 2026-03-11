import java.util.*;

public class FlightReservation {
    private String reservationNumber;
    private FlightInstance flight;
    private Map<passenger, FlightSeat> seatMap;
    private Date creationDate;
    private ReservationStatus status;
    public Flightstatus(String reservationNumber, FlightInstance flight, Date creationDate, ReservationStatus status){
        this.reservationNumber=reservationNumber;
        this.flight=flight;
        this.creationDate=creationDate;
        status= ReservationStatus.PENDING;
        seatMap= new ArrayList<>();
    }
    public static FlightReservation fetchReservationDetails(String reservationNumber){

    }
    public List<passenger> getPassengers(){
    }
}
