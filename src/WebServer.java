import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Paths;

public class WebServer {
    private final MultiLinearRegression model;
    private final HttpServer server;

    public WebServer(MultiLinearRegression model) throws IOException {
        this.model = model;
        server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        // API endpoint for predictions
        server.createContext("/api/predict", exchange -> {
            if ("POST".equals(exchange.getRequestMethod())) {
                handlePrediction(exchange);
            } else {
                exchange.sendResponseHeaders(405, -1);
            }
        });

        // Serve static files (HTML, CSS, JS)
        server.createContext("/", this::serveFile);

        server.setExecutor(null);
    }

    private void handlePrediction(HttpExchange exchange) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(exchange.getRequestBody()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        }

        // Simple JSON parsing
        String json = sb.toString();
        double size = extractValue(json, "size");
        double bedrooms = extractValue(json, "bedrooms");
        double location = extractValue(json, "location");

        double price = model.predict(size, bedrooms, location);
        
        String response = "{\"price\": " + price + "}";
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.sendResponseHeaders(200, response.getBytes().length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(response.getBytes());
        }
    }

    private double extractValue(String json, String key) {
        String search = "\"" + key + "\":";
        int start = json.indexOf(search);
        if (start == -1) return 0;
        start += search.length();
        int end = json.indexOf(",", start);
        if (end == -1) end = json.indexOf("}", start);
        return Double.parseDouble(json.substring(start, end).trim());
    }

    private void serveFile(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();
        if (path.equals("/")) {
            path = "/index.html";
        }

        String filePath = "web" + path;
        
        try {
            byte[] fileBytes = Files.readAllBytes(Paths.get(filePath));
            String contentType = getContentType(filePath);
            exchange.getResponseHeaders().set("Content-Type", contentType);
            exchange.sendResponseHeaders(200, fileBytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(fileBytes);
            }
        } catch (IOException e) {
            String response = "404 - File not found";
            exchange.sendResponseHeaders(404, response.getBytes().length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        }
    }

    private String getContentType(String filePath) {
        if (filePath.endsWith(".html")) return "text/html";
        if (filePath.endsWith(".css")) return "text/css";
        if (filePath.endsWith(".js")) return "application/javascript";
        return "text/plain";
    }

    public void start() {
        server.start();
        System.out.println("Web server started at http://localhost:8080");
    }

    public void stop() {
        server.stop(0);
    }
}
