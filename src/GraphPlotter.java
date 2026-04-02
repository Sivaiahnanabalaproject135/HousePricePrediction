import java.awt.*;
import javax.swing.*;

public class GraphPlotter extends JPanel {

    DataSet data;

    public GraphPlotter(DataSet data) {
        this.data = data;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int i = 0; i < data.features.size(); i++) {
            int x = (int) (data.features.get(i)[0] / 10);
            int y = (int) (data.labels.get(i) / 1000);

            g.fillOval(x, 300 - y, 5, 5);
        }
    }

    public static void showGraph(DataSet data) {
        JFrame frame = new JFrame("Graph");
        frame.add(new GraphPlotter(data));
        frame.setSize(500, 500);
        frame.setVisible(true);
    }
}