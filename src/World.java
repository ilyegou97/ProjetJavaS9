import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class World {
    ArrayList<Aeroport> list = new ArrayList<Aeroport>();

    public World(String fileName) {
        try {                                   // Parcour le fichier csv
            BufferedReader buf = new BufferedReader(new FileReader(fileName));
            String s = buf.readLine();          // Lire la première ligne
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
        }catch (Exception e) {
            System.out.println("File not found");
            e.printStackTrace();
        }
    }
    public ArrayList<Aeroport> getList(){
        return list;
    }

    public static void main(String[] args) {
        World w = new World("./Data/airport-codes_no_comma.csv");
        System.out.println("Found " + w.getList().size() + " airports.");
        System.out.println(w.getList().get(0));
    }
}