import java.util.HashMap;
import java.util.Map;

public class Panservices {

    private static Map<String,Pan> panmap =  new HashMap<>();
    static {

        panmap.put("FFGPE3040K" ,new Pan("12334455","HDFC","gagan enterprises","FFGPE3040K"));
        panmap.put("PPGPE3040K" ,new Pan("1343534455","InduInd","gaagansales","PPGPE3040K"));
        panmap.put("CCGPE3040K" ,new Pan("14534455","GOGO","gagaannawebserivses","CCGPE3040K"));
        panmap.put("EEGPE3040K" ,new Pan("125634455","CAmphas","gaaagunassociates","EEGPE3040K"));
        panmap.put("EEGPE3040K" ,new Pan("1236734455","HDFC","gagan enterprises","EEGPE3040K"));
    }
    public Pan getpanbyadharnumber(String aadharNumber) {

// to get values from map we have to use
        for (Pan pan : panmap.values())// this not by get
        {
            if (pan.getAadhaarNumber().equals(aadharNumber))// to check the adhar number entered is true or not
            {
                // map me key value form me entty ata hai
                return pan;// mil gya toh pan nahi mila toh beta
            }
        }
            return null;// nhi mila toh nahi hai re pagali


    }}
