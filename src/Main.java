import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {

        DataSet data = new DataSet();

        try (BufferedReader br = new BufferedReader(new FileReader("data/house_data.txt"))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                data.addData(
                    Double.parseDouble(p[0]),
                    Double.parseDouble(p[1]),
                    Double.parseDouble(p[2]),
                    Double.parseDouble(p[3])
                );
            }
        }

        MultiLinearRegression model = new MultiLinearRegression();
        model.train(data);

        // Launch Web Server
        WebServer webServer = new WebServer(model);
        webServer.start();

        // Show graph
        GraphPlotter.showGraph(data);
    }
}