package UsersOperations;

import Locations.locationResponse;
import Users.driver;

import java.util.List;
import java.util.Map;

public class bookCab {


    public locationResponse getCabDetails(String customerName,char pickUp, char dropOff , List<driver> driverList, Map<Character,Integer> location) {

        int distance=Math.abs(location.get(pickUp)-location.get(dropOff));
        int fair=distance*10;
        driver assigned=findNearByCab(driverList,pickUp,location);
        if(assigned==null){
            return null;
        }
        assigned.totalTrip++;
        assigned.totalEarnings+=fair;
        assigned.location=dropOff;
        assigned.rest=true;
        locationResponse response=new locationResponse(customerName,pickUp,dropOff,fair,assigned.name,distance);
        return response;
    }

    public driver findNearByCab(List<driver> driverList,char pickUp,Map<Character,Integer> location)
    {
        driver selected=null;
        int minDistance=Integer.MAX_VALUE;
        for(int j=0;j<driverList.size();j++)
        {
            if(driverList.get(j).location==pickUp && driverList.get(j).rest==false && selected==null)
            {
                selected=driverList.get(j);
            } else if (driverList.get(j).location==pickUp && driverList.get(j).rest==false && selected!=null) {
                if(selected.totalEarnings>driverList.get(j).totalEarnings)
                {
                    selected = driverList.get(j);
                }
            }
            else if (driverList.get(j).location==pickUp && driverList.get(j).rest==true) {
                driverList.get(j).rest=false;
            }
        }
        if(selected!=null)
            return selected;

        for(int j=0;j<driverList.size();j++)
        {

            int cabDistance = location.get(driverList.get(j).location);
            int pickupDistance = location.get(pickUp);
            int actualDistance = Math.abs(cabDistance - pickupDistance);
            if (minDistance > actualDistance && selected == null && driverList.get(j).rest==true) {
                driverList.get(j).rest=false;
                minDistance = actualDistance;
            }
            else if (minDistance > actualDistance && selected == null && driverList.get(j).rest==false) {
                selected = driverList.get(j);
            }
            else if (selected != null) {
                if (selected.totalEarnings > driverList.get(j).totalEarnings) {
                    selected = driverList.get(j);
                }
            }

        }
        return selected;
    }
}
