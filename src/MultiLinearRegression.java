public class MultiLinearRegression {

    double w1, w2, w3, bias;

    public void train(DataSet data) {
        int n = data.features.size();

        double sumX1 = 0, sumX2 = 0, sumX3 = 0, sumY = 0;

        for (int i = 0; i < n; i++) {
            double[] x = data.features.get(i);
            double y = data.labels.get(i);

            sumX1 += x[0];
            sumX2 += x[1];
            sumX3 += x[2];
            sumY += y;
        }

        // Simple weights (not perfect ML but good for demo)
        w1 = sumY / sumX1;
        w2 = sumY / sumX2;
        w3 = sumY / sumX3;
        bias = 0;
    }

    public double predict(double size, double bedrooms, double location) {
        return w1 * size + w2 * bedrooms + w3 * location + bias;
    }
}