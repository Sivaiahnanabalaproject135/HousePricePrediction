import java.util.*;

public class DataSet {
    List<double[]> features = new ArrayList<>();
    List<Double> labels = new ArrayList<>();

    public void addData(double size, double bedrooms, double location, double price) {
        features.add(new double[]{size, bedrooms, location});
        labels.add(price);
    }
}