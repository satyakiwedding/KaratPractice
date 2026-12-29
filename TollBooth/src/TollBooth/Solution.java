package TollBooth;

import java.io.*;

public class Solution {


    public static void main(String[] args) throws IOException {

        testLogFile();
        testCountJourneys();
        testCatchSpeeders();
    }

    static final String SMALL_LOG =
            "90750.191 J0X304 250E ENTRY\n" +
            "91081.684 J0X304 260E MAINROAD\n" +
            "91483.251 J0X304 270E MAINROAD\n" +
            "91874.493 J0X304 280E EXIT\n" +
            "91082.101 THX138 110E ENTRY\n" +
            "91873.920 THX138 120E MAINROAD\n" +
            "91982.102 THX138 290E EXIT\n";

    public static void testLogFile() throws IOException {
        BufferedReader reader = new BufferedReader(new StringReader(SMALL_LOG));
        LogFile logFile = new LogFile(reader);

        System.out.println("Log size: " + logFile.size());
    }

    public static void testCountJourneys() throws IOException {
        BufferedReader reader = new BufferedReader(new StringReader(SMALL_LOG));
        LogFile logFile = new LogFile(reader);

        logFile.countJourneys();
    }

    public static void testCatchSpeeders() throws IOException {
        BufferedReader reader = new BufferedReader(new StringReader(SMALL_LOG));
        LogFile logFile = new LogFile(reader);

        logFile.catchSpeeders();
    }

	
}
