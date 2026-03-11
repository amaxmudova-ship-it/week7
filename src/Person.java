public abstract class Person {
    private String name;
    private Adress address;
    private String email;
    private String phone;
    private Account account;
    public Person(String name, Adress address, String email, String phone, Account account){
        this.name=name;
        this.address=address;
        this.email=email;
        this.phone=phone;
        this.account=account;
    }
    public abstract void showRole();
}
