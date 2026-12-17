public class Aeroport {
    // Attributs de la classe
    private String IATA;
    private String Name;
    private String country;
    private double latitude;
    private double longitude;

    // Constructeur
    public Aeroport(String IATA, String Name, String country, double latitude, double longitude) {
        this.IATA = IATA;
        this.Name = Name;
        this.country = country;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Getters 
    public String getIATA() {
        return IATA;
    }
    public double getLatitude() {
        return latitude;
    }
    public double getLongitude() {
        return longitude;
    }

    // Surcharger 
    @Override
    public String toString (){
                return "Aeroport{IATA=" + IATA + ", Name=" + Name + ", country=" + country + ", latitude=" + latitude + ", longitude=" + longitude + "}";
    }

    public double calculDistance(Aeroport a) {
        double theta1 = this.latitude; 
        double theta2 = a.latitude;
        double phi1 = this.longitude;
        double phi2 = a.longitude;

        return Math.pow(theta2 - theta1, 2) + Math.pow((phi2 - phi1) * Math.cos(Math.toRadians((theta2 + theta1) / 2)), 2);
    }

    // Test de la classe Aeroport
    public static void main(String[] args) {
        Aeroport cdg = new Aeroport("CDG", "Paris Charles De Gaulle", "FR", 49.0097, 2.5479);
        Aeroport ory = new Aeroport("ORY", "Paris Orly", "FR", 48.7233, 2.3794);
        Aeroport dxb = new Aeroport("DXB", "Dubai International", "AE", 25.2528, 55.3644);

        System.out.println(cdg);
        System.out.println(ory);
        System.out.println("Code de CDG : " + cdg.getIATA());
        System.out.println("Distance CDG-ORY : " + cdg.calculDistance(ory));
        System.out.println("Distance CDG-DXB : " + cdg.calculDistance(dxb));
    }
}