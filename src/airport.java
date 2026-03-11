import java.sql.Array;
import java.util.ArrayList;

public class airport {
    private String name;
    private Adress address;
    private String code;
    private List<Flight> flights;
    public airport(String name, String code, Adress address){
        this.name=name;
        this.code=code;
        this.address=address;
        flights=new ArrayList<>();
    }
    public void addFlight(Flight flight){
        flights.add(flight);
    }
    public List<Flight> getFlights(){
        return flights;
    }
}
