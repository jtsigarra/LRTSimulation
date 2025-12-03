package lrt;

import java.time.LocalTime;
import java.util.List;
import javax.swing.*;

public class TrainSimulatorGUI {
    public static void main(String[] args) {
        
        List<Station> stations = List.of(
            new Station("Fernando Poe Jr.", 0),
            new Station("Balintawak", 1.870),
            new Station("Monumento", 2.250),
            new Station("5th Avenue", 1.087),
            new Station("R. Papa", 0.954),
            new Station("Blumentritt", 0.927),
            new Station("Tayuman", 0.671),
            new Station("Bambang", 0.618),
            new Station("Doroteo Jose", 0.648),
            new Station("Carriedo", 0.685),
            new Station("Central Terminal", 0.725),
            new Station("United Nations", 1.214),
            new Station("Pedro Gil", 0.754),
            new Station("Quirino", 0.794),
            new Station("Vito Cruz", 0.827),
            new Station("Gil Puyat", 1.061),
            new Station("Libertad", 0.730),
            new Station("EDSA", 1.010),
            new Station("Baclaran", 0.588),
            new Station("Redemptorist-Aseana", 0.869),
            new Station("MIA Road", 1.303),
            new Station("PITX", 1.141),
            new Station("Ninoy Aquino Avenue", 1.393),
            new Station("Dr. Santos", 1.646)
        );

        JFrame frame = new JFrame("Train Simulator");
        TrackPanel panel = new TrackPanel(stations);

        frame.add(panel);
        frame.setSize(800, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Example: move train along stations every second
        Tracks tracksObj = new Tracks(stations); // your Tracks object
        Train train = new Train("LRT-1", 0, tracksObj, LocalTime.of(4, 30), panel);
        new Thread(train).start();
    }
}
