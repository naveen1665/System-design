package UsersOperations;

import Users.admin;
import Users.customer;
import Users.driver;

import java.util.List;

public class validateUser {
    public boolean isDriver(List<driver> driverList,String uname,int upass){
            for(int i=0;i<driverList.size();i++){
                if(driverList.get(i).name.equals(uname) && driverList.get(i).pass==upass)
                    return true;
            }
            return false;
    }
    public boolean isAdmin(List<admin> adminList, String uname, int upass){
        for(int i=0;i<adminList.size();i++){
            if(adminList.get(i).name.equals(uname) && adminList.get(i).pass==upass)
                return true;
        }
        return false;
    }
    public  boolean isCustomer(List<customer> customerList, String uname, int upass){
        for(int i=0;i<customerList.size();i++){
            if(customerList.get(i).name.equals(uname) && customerList.get(i).pass==upass)
                return true;
        }
        return false;
    }
}
