package lrt;

import java.awt.*;
import java.util.List;
import javax.swing.*;

public class TrackPanel extends JPanel {

    private List<Station> stations;
    private double trainX; // smooth X position of train

    public TrackPanel(List<Station> stations) {
        this.stations = stations;
    }

    /** Update train's position smoothly from fromIndex to toIndex based on progress [0.0-1.0] */
    public void setTrainPositionSmooth(int fromIndex, int toIndex, double progress) {
        int[] xCoords = getStationXCoords();
        trainX = xCoords[fromIndex] + (xCoords[toIndex] - xCoords[fromIndex]) * progress;
        repaint();
    }

    /** Return X coordinates of stations based on cumulative distance */
    public int[] getStationXCoords() {
        int padding = 50;
        int panelWidth = getWidth() - 2 * padding;

        double[] cumulative = new double[stations.size()];
        cumulative[0] = 0;
        for (int i = 1; i < stations.size(); i++) {
            cumulative[i] = cumulative[i - 1] + stations.get(i).getDistance();
        }
        double totalDistance = cumulative[stations.size() - 1];

        int[] xCoords = new int[stations.size()];
        for (int i = 0; i < stations.size(); i++) {
            xCoords[i] = padding + (int)((cumulative[i] / totalDistance) * panelWidth);
        }
        return xCoords;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (stations == null || stations.isEmpty()) return;

        int[] xCoords = getStationXCoords();
        int y = getHeight() / 2;

        // Draw stations
        g.setColor(Color.BLACK);
        for (int i = 0; i < stations.size(); i++) {
            int x = xCoords[i];
            g.fillRect(x - 10, y - 10, 20, 20);
            g.drawString(stations.get(i).getName(), x - 30, y + 25);
        }

        // Draw train
        int trainY = y - 30;
        g.setColor(Color.RED);
        g.fillOval((int)trainX - 10, trainY - 10, 20, 20);
    }
}
