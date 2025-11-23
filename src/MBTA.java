import java.util.*;

public class MBTA {

    public static Map<String, String[]> subwayLines = new HashMap<>();
    static {
        subwayLines.put("Red", new String[]{"South Station", "Park Street", "Kendall", "Central",
                "Harvard", "Porter", "Davis", "Alewife"});
        subwayLines.put("Green", new String[]{"Government Center", "Park Street", "Boylston",
                "Arlington", "Copley", "Hynes", "Kenmore"});
        subwayLines.put("Orange", new String[]{"North Station", "Haymarket", "Park Street",
                "State", "Downtown Crossing", "Chinatown", "Back Bay", "Forest Hills"});
    }

    public static int index(String[] line, String station) {
        for (int i = 0; i < line.length; i++) {
            if (line[i].equals(station)) {
                return i;
            }
        }
        return 0;
    }

    public static int stopsBetweenStations(String startLine, String startStation, String endLine, String endStation) {
        String[] start = subwayLines.get(startLine);
        String[] end = subwayLines.get(endLine);

        if (startLine.equals(endLine)) {
            return Math.abs(index(start, startStation) - index(start, endStation));
        } else {
            int startToPark = Math.abs(index(start, startStation) - index(start, "Park Street"));
            int parkToEnd = Math.abs(index(end, "Park Street") - index(end, endStation));
            return startToPark + parkToEnd;
        }
    }

    public static void main(String[] args) {
        System.out.println(stopsBetweenStations("Red", "Alewife", "Red", "Alewife")); // 0
        System.out.println(stopsBetweenStations("Red", "Alewife", "Red", "South Station")); // 7
        System.out.println(stopsBetweenStations("Red", "South Station", "Green", "Kenmore")); // 6
    }
}
