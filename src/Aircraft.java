import java.util.ArrayList;

public class Aircraft {
    private String name;
    private String model;
    private int manufacturingYear;
    private List<Seat> seats;
    private List<FlightInstance> flightInstance;
    public Aircraft(String name, String model, int manufacturingYear){
        this.name=name;
        this.model=model;
        this.manufacturingYear=manufacturingYear;
        seats=new ArrayList<>();
        flightInstance= new ArrayList<>();
    }
    public List<FlightInstance> getFlights(){
        return flightInstance;
    }
    public void addSeat(Seat s){
        seats.add(s);
    }
}
