package pr3.part2;

import java.util.Date;

public class TestDate {
    public static void main(String[] args) {
        Date[] dates = new Date[10];
        System.out.println(dates[0]); // null
        dates[0] = new Date();
        System.out.println(dates[0].toString());
    }
}
