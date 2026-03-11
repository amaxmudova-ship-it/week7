import java.util.Date;

public class FlightInstance {
    private Date departureTime;
    private String gate;
    private Flightstatus status;
    private Aircraft aircraft;
    public Flightstatus(Date departureTime,String gate,Aircraft aircraft){
        this.departureTime=departureTime;
        this.gate=gate;
        this.aircraft=aircraft;
        this.status=Flightstatus.SCHEDULED;
    }
    public boolean cancel(){
        status=Flightstatus.CANCELLED;
        return true;
    }
    public void updateStatus(Flightstatus status){
        this.status=status;
    }
}
