import java.util.ArrayList;
import java.util.Scanner;

/* ================= Room  Module================= */

abstract class Room {

    private int roomNumber;
    private String roomType;
    private double price;
    private boolean isAvailable;
    private String status;

    public Room(int roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;

        this.isAvailable = true;
        this.status = "Free";
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public double getPrice() {
        return price;
    }

    public boolean isBooked() {
        return !isAvailable;
    }

    public void setBooked(boolean b) {
        isAvailable = !b;

        if (b) {
            status = "Booked";
        } else {
            status = "Free";
        }
    }

    public void showBasic() {
        System.out.println("Room No : " + roomNumber);
        System.out.println("Type    : " + roomType);
        System.out.println("Price   : " + price);
        System.out.println("Status  : " + status);
    }

    public abstract double calculateBill(int days);
    public abstract void showDetails();
}

/* ================= ROOM TYPES ================= */

class SingleRoom extends Room {

    public SingleRoom(int n) {
        super(n, "Single", 3000);
    }

    public double calculateBill(int d){
        return d * getPrice();
    }

    public void showDetails(){
        System.out.println("---- Single Room ----");
        showBasic();
    }
}

class DeluxeRoom extends Room{

    public DeluxeRoom(int n){
        super(n, "Deluxe", 6000);
    }

    public double calculateBill(int d){
        return d * getPrice() * 1.10;
    }

    public void showDetails() {
        System.out.println("---- Deluxe Room ----");
        showBasic();
    }
}

class LuxuryRoom extends Room{

    public LuxuryRoom(int n){
        super(n, "Luxury", 10000);
    }

    public double calculateBill(int d){
        return d * getPrice() * 1.15;
    }

    public void showDetails(){
        System.out.println("---- Luxury Room ----");
        showBasic();
    }
}

//................ Customer Module ............... //

abstract class Person{
    protected int id;
    protected String name;
    protected String phone;

    public Person(int id,String name,String phone){
        this.id =id;
        this.name =name;
        this.phone =phone;
    }
    //.........use Getter.........//

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getPhone(){
        return phone;
    }

    // .........Use Setter.......//

    public void setName(String name){
        this.name =name;
    }

    public void setPhone(String phone){
        this.phone =phone;
    }

    public abstract void displayInfo();
}
//..Inheritance...
class Customer extends Person{
    String email;
    String address;
    public Customer(int id,String name, String phone,
                    String email,String address){

        super(id,name,phone);
        this.email =email;
        this.address =address;
    }
    public void setEmail(String email){
        this.email = email;
    }

    public String getEmail(){
        return email;
    }

    public void setAddress(String address){
        this.address = address;
    }
    public String getAddress(){
        return address;
    }

    public void displayInfo(){
        System.out.println("....................");
        System.out.println("ID     :" + getId());
        System.out.println("Name   :" + getName());
        System.out.println("Phone  :" + getPhone());
        System.out.println("Email  :" + getEmail());
        System.out.println("Address:" + getAddress());
    }
}
// ================= Booking Module ================= //

class Booking{

    Customer customer;
    Room room;
    int days;

    public Booking(Customer customer,Room room,int days){

        this.customer =customer;
        this.room =room;
        this.days =days;

        this.room.setBooked(true);
    }

    public void show(){

        System.out.println("\n====================");
        System.out.println("BOOKING DETAILS");
        System.out.println("====================");

        System.out.println("Customer ID   :" + customer.getId());
        System.out.println("Customer Name :" + customer.getName());

        System.out.println("Room Number   :" + room.getRoomNumber());

        System.out.println("Days Stayed   :" + days);

        double bill = room.calculateBill(days);
        System.out.println("Total Bill    :" + bill);

        System.out.println(".................\n");
    }
} 

// ================= Bill Module ================= //

class Bill{

    Room room;        this.days =days;

    int days;

    public Bill(Room room,int days){

        this.room =room;
    }

    public void printBill(){

        System.out.println("\n====================");
        System.out.println("      BILL RECEIPT");
        System.out.println("====================");

        System.out.println("Room Number :" + room.getRoomNumber());
        System.out.println("Days Stayed :" + days);

        // Bill calculation...
        double amount = room.calculateBill(days);
        System.out.println("Room Amount :" + amount);

        // Tax calculation...
        double tax = amount * 0.10;
        System.out.println("Tax (10%)   :" + tax);

        // Total bill
        double total = amount + tax;
        System.out.println("TOTAL BILL  :" + total);

        System.out.println("====================\n");
    }
}

// ================= Admin  Module ================= //

class Admin{
    String user;
    String pass;

    public Admin(String u, String p){
        user =u;
        pass =p;
    }

    public boolean login(String u, String p){
        return user.equals(u) && pass.equals(p);
    }

    public void viewRooms(ArrayList<Room> rooms){
        for (Room r : rooms){
            r.showDetails();
        }
    }

    public void viewCustomers(ArrayList<Customer> customers){
        for (Customer c : customers){
            c.displayInfo();
        }
    }

    public void viewBookings(ArrayList<Booking> bookings){
        for (Booking b : bookings){
            b.show();
        }
    }
}

//================= MAIN System =================//

public class HotelMAnagementSystem{

    static ArrayList<Customer> customers =new ArrayList<>();
    static ArrayList<Room> rooms =new ArrayList<>();
    static ArrayList<Booking> bookings =new ArrayList<>();

    static Scanner sc =new Scanner(System.in);

    public static void main(String[] args){

        Admin admin =new Admin("HAPPY","2266");

        System.out.print(" Enter Username: ");
        String u =sc.next();

        System.out.print("Enter Password: ");
        String p =sc.next();

        if (!admin.login(u, p)){
            System.out.println("Login Failed!");
            return;
        }

        int choice;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 Add Customer");
            System.out.println("2 View Customers");
            System.out.println("3 Delete Customer");
            System.out.println("4 Add Room");
            System.out.println("5 View Rooms");
            System.out.println("6 Book Room");
            System.out.println("7 View Bookings");
            System.out.println("8 Exit");

            choice = sc.nextInt();

            // ...... Add Customer....... //
            if (choice == 1){
                System.out.print("ID:");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Name:");
                String name =sc.nextLine();

                System.out.print("Phone:");
                String phone =sc.nextLine();

                System.out.print("Email:");
                String email =sc.nextLine();

                System.out.print("Address:");
                String address =sc.nextLine();

                customers.add(new Customer(id,name,phone,email,address));
            }

            //...........View Customer..............//
            else if (choice == 2){
                admin.viewCustomers(customers);
            }

            //...........Delete Customer.............//
            else if (choice == 3){
                System.out.print("Enter ID to Delete:");
                int id =sc.nextInt();

                boolean found =false;

                for (int i = 0;i < customers.size();i++){
                    if (customers.get(i).getId() == id){
                        customers.remove(i);
                        found =true;
                        System.out.println("Deleted Successfully!");
                        break;
                    }
                }
                if (!found){
                    System.out.println("Customer Not Found!");
                }
            }

            // ===== Add Room ===== //
            else if (choice == 4){

                System.out.print("Room No: ");
                int rn = sc.nextInt();

                System.out.println("1 Single 2 Deluxe 3 Luxury");
                int t = sc.nextInt();

                if (t == 1) rooms.add(new SingleRoom(rn));
                else if (t == 2) rooms.add(new DeluxeRoom(rn));
                else rooms.add(new LuxuryRoom(rn));
            }

            // ===== VIEW ROOMS =====//
            else if (choice == 5){
                admin.viewRooms(rooms);
            }

            // ===== BOOK ROOM ===== //
            else if (choice == 6){

                System.out.print("Customer ID:");
                int cid = sc.nextInt();

                System.out.print("Room No:");
                int rn = sc.nextInt();

                System.out.print("Days:");
                int days = sc.nextInt();

                Customer c =null;
                Room r =null;

                for (Customer x : customers){
                    if (x.getId() == cid) c = x;
                }

                for (Room x : rooms){
                    if (x.getRoomNumber() == rn && !x.isBooked()) r = x;
                }

                if (c != null && r != null){

                    bookings.add(new Booking(c,r,days));

                    Bill b = new Bill(r, days);
                    b.printBill();

                } else {
                    System.out.println("Booking Failed!");
                }
            }

            // ===== VIEW BOOKING ===== //
            else if(choice == 7){
                admin.viewBookings(bookings);
            }

        } while(choice != 8);

        System.out.println("System Closed");
    }
}