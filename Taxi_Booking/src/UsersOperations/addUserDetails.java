package UsersOperations;

import Users.admin;
import Users.customer;
import Users.driver;

import java.util.Arrays;
import java.util.List;

public class addUserDetails {
    public void addDriver(List<driver> drivers) {
        drivers.addAll(Arrays.asList(
                new driver("aaa",111,25,'D'),
                new driver("bbb",222,36,'G'),
                new driver("ccc",333,31,'H'),
                new driver("ddd",444,28,'A')
        ));
    }
    public void addCustomer(List<customer> customers) {
        customers.addAll(Arrays.asList(
                new customer("ww",55,25),
                new customer("xx",66,36),
                new customer("yy",77,31),
                new customer("zz",88,28)
        ));
    }
    public void addAdmin(List<admin> admins) {
        admins.add(new admin("xxx",111));
    }

    public void displayUserDetails(List<admin> admins,List<customer> customers,List<driver> drivers) {
        System.out.println(admins);
        System.out.println(customers);
        System.out.println(drivers);
    }

}
