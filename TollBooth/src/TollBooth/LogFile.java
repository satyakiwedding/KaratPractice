package TollBooth;

import java.io.*;
import java.security.KeyStore.Entry;
import java.util.*;

public class LogFile {
	
	/*
     * Represents a file containing log lines converted to LogEntry objects
     */

    List<LogEntry> logEntries;

    public LogFile(BufferedReader reader) throws IOException {
        this.logEntries = new ArrayList<>();

        String line = reader.readLine();
        while (line != null) {
            LogEntry logEntry = new LogEntry(line.strip());
            this.logEntries.add(logEntry);
            line = reader.readLine();
        }
    }

    public LogEntry get(int index) {
        return this.logEntries.get(index);
    }

    public int size() {
        return this.logEntries.size();
    }

    public int countJourneys() {
//        int count = 0;
//
//        List<String> vehicles = new ArrayList<>();
//
//        for (LogEntry logEntry : logEntries) {
//            String booth = logEntry.getBoothType();
//            String license = logEntry.getLicensePlate();
//
//            if ("ENTRY".equalsIgnoreCase(booth)) {
//                vehicles.add(license);
//            } else if ("EXIT".equalsIgnoreCase(booth) && vehicles.contains(license)) {
//                count++;
//                vehicles.remove(license);
//            }
//        }
//
//        System.out.println("Count Journey : " + count);
//        return count;
    	int count=0;
    	List<String> licenseslist= new ArrayList<String>();
    	for(LogEntry entry:logEntries)
    	{
    		String license= entry.getLicensePlate();
    		String booth= entry.getBoothType();
    		if(booth.equalsIgnoreCase("ENTRY"))
    		{
    			licenseslist.add(license);
    		}
    		else if(booth.equalsIgnoreCase("EXIT") && licenseslist.contains(license))
    		{
    			count++;
    			licenseslist.remove(license);
    		}
    	}
    	return count;
    }

    public List<String> catchSpeeders() {

//        List<String> speeders = new ArrayList<>();
//        Map<String, List<LogEntry>> mapLogs = new HashMap<>();
//
//        for (LogEntry entry : logEntries) {
//            String license = entry.getLicensePlate();
//            String booth = entry.getBoothType();
//
//            if ("ENTRY".equalsIgnoreCase(booth)) {
//                mapLogs.computeIfAbsent(license, k -> new ArrayList<>()).add(entry);
//
//            } else if ("MAINROAD".equalsIgnoreCase(booth) && mapLogs.containsKey(license)) {
//                mapLogs.get(license).add(entry);
//
//            } else if ("EXIT".equalsIgnoreCase(booth) && mapLogs.containsKey(license)) {
//                mapLogs.get(license).add(entry);
//
//                if (speedCheck(mapLogs.get(license))) {
//                    speeders.add(license);
//                }
//
//                mapLogs.remove(license);
//            }
//        }
//
//        System.out.println("Speeders : " + speeders);
//        return speeders;
    
    	List<String> speeders= new ArrayList<String>();
    	Map<String,List<LogEntry>> logentrymap= new HashMap<String, List<LogEntry>>();
    	
    	for(LogEntry log:logEntries)
    	{
    		String license= log.getLicensePlate();
    		String booth= log.getBoothType();
    		if(booth.equalsIgnoreCase("ENTRY"))
    		{
    			logentrymap.computeIfAbsent(license, k-> new ArrayList<LogEntry>()).add(log);
    		}
    		else if(booth.equalsIgnoreCase("MAINROAD") && logentrymap.containsKey(license))
    		{
    			logentrymap.get(license).add(log);
    		}
    		else if(booth.equalsIgnoreCase("EXIT") && logentrymap.containsKey(license))
    		{
    			logentrymap.get(license).add(log);
    			if(speedCheck(logentrymap.get(license)))
    			{
    				speeders.add(license);
    			}
    			logentrymap.remove(license);
    		}
    	}
    	return speeders;
    }

    public boolean speedCheck(List<LogEntry> logEntries) {

        int count = 0;

        for (int i = 0; i < logEntries.size() - 1; i++) {

            int diffDis = Math.abs(
                    logEntries.get(i + 1).getLocation() -
                    logEntries.get(i).getLocation()
            );

            float diffTime = Math.abs(
                    logEntries.get(i + 1).getTimestamp() -
                    logEntries.get(i).getTimestamp()
            );

            if (diffDis != 10) continue;

            double speed = (diffDis / diffTime) * 3600;

            if (speed >= 130) return true;

            if (speed >= 120) count++;

            if (count >= 2) return true;
        }

        return false;
    }

}
