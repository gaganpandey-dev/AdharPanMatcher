import java.util.HashMap;
import java.util.Map;

public class Aadharservice {

private static Map<String, Adhar> aadharMap = new HashMap<>();
 static {
     aadharMap.put("12334455",new Adhar("12334455", "bengluru cybercity","Savita devi","ashwin upadhayay", 27302));
             aadharMap.put("1343534455",new Adhar("134354455", "bengluru cybercity","Savita devi","ashwin upadhayay", 37352));
             aadharMap.put("14534455",new Adhar("14534455", "bengluru cybercity","Savita devi","ashwin upadhayay", 27452));
             aadharMap.put("125634455",new Adhar("125634455", "bengluru cybercity","Savita devi","ashwin upadhayay", 27352));
             aadharMap.put("156334455",new Adhar("156334455", "bengluru cybercity","Savita devi","ashwin upadhayay", 24552));
             aadharMap.put("1236734455",new Adhar("123674455", "bengluru cybercity","Savita devi","ashwin upadhayay", 267452));

 }
 public  Adhar getaadharbynumber(String aadharNumber){
      return aadharMap.get(aadharNumber);
 }
}
