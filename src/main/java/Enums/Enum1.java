package Enums;

import Datatypes.realtest;
import Encapsulation.Encapsullation;
import Methods.testingmethod;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import static Enums.time.localTimes;

enum  level {
    Januaary,
    Feburarey,
    Marrch
}
class time {
 private testingmethod test;

 public time(testingmethod test) {
     this.test = test;
 }
  public static void localTimes()
    {
        LocalTime time = LocalTime.now();
        LocalDateTime localDateTime = LocalDateTime.now();
        System.out.println("Before Formatting " + time + " and " + localDateTime);
    }
    public int testingmethods(int loan) {
      return test.myloan(loan);
    }
}
    public class Enum1 {
    public static void main(String[] args) {
        testingmethod test = new testingmethod();
        time times=  new time(test);
        level level1 = level.Januaary;
        System.out.println(level1);
        localTimes();
        int result = times.testingmethods(3000);
        System.out.println(result);
    }
}