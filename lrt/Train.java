package lrt;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.SwingUtilities;

public class Train implements Runnable {

    private String name;
    private int currentStation;
    private boolean forward = true; // direction
    private Tracks tracks;
    private LocalTime currentTime;
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("hh:mm a");
    private TrackPanel panel;

    public Train(String name, int startIndex, Tracks tracks, LocalTime startTime, TrackPanel panel) {
        this.name = name;
        this.currentStation = startIndex;
        this.tracks = tracks;
        this.currentTime = startTime;
        this.panel = panel;
    }

    @Override
    public void run() {
        while (true) {
            Station current = tracks.getStation(currentStation);
            System.out.println(name + " arrived at " + current.getName() + " at " + currentTime.format(TIME_FORMAT));

            // simulate 1-minute dwell
            try {
                Thread.sleep(1000);
                currentTime = currentTime.plusSeconds(60);
                System.out.println(name + " left " + current.getName() + " at " + currentTime.format(TIME_FORMAT));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }

            moveToNextStation();
        }
    }

    private void moveToNextStation() {
        int lastIndex = tracks.getStationCount() - 1;
        int nextIndex;

        if (forward) {
            nextIndex = currentStation < lastIndex ? currentStation + 1 : currentStation - 1;
            if (currentStation == lastIndex) forward = false;
        } else {
            nextIndex = currentStation > 0 ? currentStation - 1 : currentStation + 1;
            if (currentStation == 0) forward = true;
        }

        Station next = tracks.getStation(nextIndex);
        travelToStation(next, nextIndex);

        currentStation = nextIndex;
    }

    private void travelToStation(Station next, int nextIndex) {
        double distance = next.getDistance(); // km
        double speed = 40.0; // km/h
        double travelTimeSeconds = (distance / speed) * 3600; // in seconds

        int steps = (int) travelTimeSeconds; // one step per simulated second
        int fromIndex = currentStation;

        for (int i = 1; i <= steps; i++) {
            final double progress = (double)i / steps;
            SwingUtilities.invokeLater(() -> panel.setTrainPositionSmooth(fromIndex, nextIndex, progress));

            try {
                Thread.sleep(30000); // 1 real second = 1 simulated second
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
            currentTime = currentTime.plusSeconds(1);
        }
    }
}
