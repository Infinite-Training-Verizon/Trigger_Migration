package Collections;

import java.util.HashMap;
import java.util.Iterator;

public class HashMaps {
    public static void main(String[] args) {
        HashMap<String ,Integer> hm = new HashMap<String ,Integer>();
            hm.put("FirstName", 24);
            hm.put("SecondName", 25);
            hm.put("ThirdName", 26);
            hm.put("FourthName", 27);

            if(hm.containsKey("FirstNams")) {
                for (String key : hm.keySet()) {
                    System.out.println(key);
                }
            }else{
                System.out.println(hm);
                }

            }
        }
