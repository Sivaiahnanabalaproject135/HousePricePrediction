import javax.swing.*;

public class GUI {

    public GUI(MultiLinearRegression model) {

        JFrame frame = new JFrame("House Price Predictor");

        JTextField sizeField = new JTextField();
        JTextField bedField = new JTextField();
        JTextField locField = new JTextField();

        JButton predictBtn = new JButton("Predict");

        JLabel result = new JLabel("Result: ");

        sizeField.setBounds(50, 50, 150, 30);
        bedField.setBounds(50, 100, 150, 30);
        locField.setBounds(50, 150, 150, 30);
        predictBtn.setBounds(50, 200, 150, 30);
        result.setBounds(50, 250, 300, 30);

        frame.add(sizeField);
        frame.add(bedField);
        frame.add(locField);
        frame.add(predictBtn);
        frame.add(result);

        frame.setSize(400, 400);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        predictBtn.addActionListener(e -> {
            double size = Double.parseDouble(sizeField.getText());
            double bed = Double.parseDouble(bedField.getText());
            double loc = Double.parseDouble(locField.getText());

            double price = model.predict(size, bed, loc);
            result.setText("Predicted Price: " + price);
        });
    }
}