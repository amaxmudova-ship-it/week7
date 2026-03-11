import java.util.ArrayList;

public class Customer extends Person{
    private String frequentFlyerNumber;
    private List<Itinerary>itineraries;
    public Customer(String name, Adress address, String email, String phone, Account account,String frequentFlyerNumber){
        super(name, address, email, phone, account);
        this.frequentFlyerNumber=frequentFlyerNumber;
        itineraries=new ArrayList<>();
    }
    public void showRole(){
        System.out.println(name+"is a Customer");
    }
    public void addItinerary(Itinerary i){
        itineraries.add(i);
    }
    public List<Itinerary> getItineraries(){
        return itineraries;
    }
}
