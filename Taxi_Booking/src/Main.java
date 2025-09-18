import Locations.Locations;
import Users.admin;
import Users.customer;
import Users.driver;
import UsersOperations.addUserDetails;
import UsersOperations.bookCab;
import UsersOperations.validateUser;
import Locations.locationResponse;

import java.util.*;

public class Main {
    public static void main(String[] args) {


        List<driver> driverList = new ArrayList<driver>();
        List<customer> customerList = new ArrayList<customer>();
        List<admin> adminList = new ArrayList<admin>();

        //-- the Object is created and the value is insererted succesfully ---//
        addUserDetails userDetails=new addUserDetails();
        userDetails.addDriver(driverList);
        userDetails.addCustomer(customerList);
        userDetails.addAdmin(adminList);
        userDetails.displayUserDetails(adminList,customerList,driverList);
        // --------------------------------------------------------------//



        //------------------------Add the Location----------------------//

        Map<Character,Integer> location=new LinkedHashMap<Character,Integer>();
        Locations locations=new Locations();
        locations.addLocation(location);

        //--------------------------1. Login ---------------------------//
        Scanner sc = new Scanner(System.in);
        boolean validationFlag=true;
        validateUser validateUser = new validateUser();
        System.out.println("Enter 1 for Driver ");
        System.out.println("Enter 2 for Customer");
        System.out.println("Enter 3 for Admin");
        int choice = sc.nextInt();
        if(choice==1){
            System.out.println("Enter Driver Name");
            String driverName = sc.next();
            System.out.println("Enter Driver Pass");
            int driverPass = sc.nextInt();
            if(!(validateUser.isDriver(driverList,driverName,driverPass))) {
                validationFlag = false;
            }
        }
        else if(choice==2){
            System.out.println("Enter Customer Name");
            String customerName = sc.next();
            System.out.println("Enter Customer Pass");
            int customerPass = sc.nextInt();
            if(!(validateUser.isCustomer(customerList,customerName,customerPass))) {
                validationFlag = false;
            }
        }
        else if(choice==3){
            System.out.println("Enter Admin Name");
            String adminName = sc.next();
            System.out.println("Enter Admin Pass");
            int adminPass = sc.nextInt();
            if(!(validateUser.isAdmin(adminList,adminName,adminPass))) {
                validationFlag = false;
            }
        }
        else
        {
            System.out.println("Invalid choice");
        }

        if(!validationFlag){
            System.out.println("Invalid User ...");
            return;
        }

        //----------------Customer Cab Booking------------//
        if(choice==2 && validationFlag){
            while(true){
                System.out.println("Enter 1 for Booking");
                System.out.println("Enter 2 for Exit");
                int option=sc.nextInt();
                if(option==1){
                    System.out.println("Enter your Name");
                    String customerName = sc.next();
                    System.out.println("Enter the Pick up Location");
                    char pickup = sc.next().charAt(0);
                    System.out.println("Enter the Drop Off Location");
                    char dropOff = sc.next().charAt(0);
                    bookCab cab=new bookCab();
                    locationResponse response=cab.getCabDetails(customerName,pickup,dropOff,driverList,location);
                    if(response==null){
                        System.out.println("All cabs are busy right now ....");
                    }
                    System.out.println("Name : "+response.customerName);
                    System.out.println("Driver Name : "+response.driverName);
                    System.out.println("Pickup : "+response.pickUp);
                    System.out.println("Drop Off : "+response.dropOff);
                    System.out.println("Total Distance: "+response.totalDistance);
                    System.out.println("Estimated Fair : "+response.fair);
                }
                else if(option==2){
                    return;
                }
                else {
                    System.out.println("Invalid choice");
                }
            }

        }
    }
}