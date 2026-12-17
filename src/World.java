import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class World {
    ArrayList<Aeroport> list = new ArrayList<Aeroport>();

    // Constructeur : lit le CSV et garde les large_airport
    public World(String fileName) {
        try {
            BufferedReader buf = new BufferedReader(new FileReader(fileName));
            String s = buf.readLine();
            while (s != null) {
                s = s.replaceAll("\"", "");
                String fields[] = s.split(",");
                if (fields[1].equals("large_airport")) {
                    String IATA = fields[9];
                    String name = fields[2];
                    String country = fields[5];
                    double longitude = Double.parseDouble(fields[11]);
                    double latitude = Double.parseDouble(fields[12]);
                    list.add(new Aeroport(IATA, name, country, latitude, longitude));
                }
                s = buf.readLine();
            }
            buf.close();
        } catch (Exception e) {
            System.out.println("File not found");
            e.printStackTrace();
        }
    }

    public ArrayList<Aeroport> getList() {
        return list;
    }

    // Distance entre deux points
    private double distance(double lon1, double lat1, double lon2, double lat2) {
        double theta1 = lat1; 
        double theta2 = lat2;
        double phi1 = lon1;
        double phi2 = lon2;

        return Math.pow(theta2 - theta1, 2) + Math.pow((phi2 - phi1) * Math.cos(Math.toRadians((theta2 + theta1) / 2)), 2);
    }

    public Aeroport findNearestAirport(double longitude, double latitude) {
        Aeroport plusProche = null;
        double distanceMin = Double.MAX_VALUE;

        for (Aeroport a : list) {
            double d = distance(longitude, latitude, a.getLongitude(), a.getLatitude());
            if (d < distanceMin) {
                distanceMin = d;
                plusProche = a;
            } 
        }
        return plusProche;
    }

    public Aeroport findByCode(String code) {
        for (Aeroport a : list) {
            if (a.getIATA().equals(code)) {
                return a;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        World w = new World("./Data/airport-codes_no_comma.csv");
        System.out.println("Found " + w.getList().size() + " large airports.");

        /*Aeroport paris = w.findNearestAirport(2.316, 48.866);
        double distance = w.distance(2.316, 48.866, paris.getLongitude(), paris.getLatitude());
        System.out.println(paris);
        System.out.println(distance);*/

        Aeroport dxb = w.findByCode("DXB");
        double distanceDXB = w.distance(2.316, 48.866, dxb.getLongitude(), dxb.getLatitude());
        System.out.println(dxb);
        System.out.println(distanceDXB);
    }
}