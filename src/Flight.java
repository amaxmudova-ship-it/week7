import java.util.ArrayList;
import java.util.List;
public class Flight {
    private String flightNumber;
    private airport departure;
    private airport arrival;
    private int durationInMinutes;
    private List<WeeklySchedules> weeklySchedules;
    private List<CustomSchedules> customSchedules;
    private List<FlightInstance> flightInstances;
    public Flight(String flightNumber, airport departure, airport arrival, int durationInMinutes){
        this.flightNumber=flightNumber;
        this.departure=departure;
        this.arrival=arrival;
        this.durationInMinutes=durationInMinutes;
        weeklySchedules= new ArrayList<>();
        customSchedules= new ArrayList<>();
        flightInstances= new ArrayList<>();
    }

}
