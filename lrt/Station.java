package lrt;

public class Station {

    private String name;
    private double distance;

    public Station(String name, double distance) {
        this.name = name;
        this.distance = distance;
    }

    public String getName() {
        return name;
    }

    public double getDistance(){
        return distance;
    }
}
