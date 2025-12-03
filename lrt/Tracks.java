package lrt;
import java.util.List;


public class Tracks {

    private List<Station> stations;

    public Tracks(List<Station> stations) {
        this.stations = stations;
    }

    public void addStation(Station station) {
        stations.add(station);
    }

    public Station getStation(int index) {
        return stations.get(index);
    }

    public int getStationCount() {
        return stations.size();
    }
}
