import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.InetSocketAddress;
import java.util.logging.*;

public class AdmissionServer1 {
    private static final Logger logger = Logger.getLogger(AdmissionServer1.class.getName());

    public static void main(String[] args) {
        // Configure logging
        try {
            InputStream configStream = AdmissionServer1.class.getResourceAsStream("logging.properties");
            if (configStream != null) {
                LogManager.getLogManager().readConfiguration(configStream);
            } else {
                System.err.println("Logging configuration file not found. Using default settings.");
                Logger.getLogger("").setLevel(Level.INFO);
            }
        } catch (IOException e) {
            System.err.println("Could not load logging configuration: " + e.getMessage());
            Logger.getLogger("").setLevel(Level.INFO);
        }

        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(12345), 0);
            server.createContext("/", new RequestHandler());
            server.setExecutor(null); // Creates a default executor
            server.start();
            logger.info("Admission server is running on port 12345...");
        } catch (IOException e) {
            logger.severe("Server exception: " + e.getMessage());
        }
    }

    static class RequestHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // Set CORS headers
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "POST, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");

            // Handle OPTIONS request
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1); // No content for preflight
                return;
            }

            if ("POST".equals(exchange.getRequestMethod())) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(exchange.getRequestBody()));
                String request = reader.readLine();
                logger.info("Received request: " + request); // Log the request
                String response = handleRequest(request);

                exchange.sendResponseHeaders(200, response.getBytes().length);
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
            } else {
                exchange.sendResponseHeaders(405, -1); // Method Not Allowed
            }
        }

        private String handleRequest(String request) {
            if (request == null || request.trim().isEmpty()) {
                return "Please ask a valid question.";
            }

            switch (request.toLowerCase()) {
                case "hi":
        case "hello":
        case "hey":
            return "Hi there! How can I assist you today?";
        case "bye":
        case "goodbye":
        case "see you later":
            return "Goodbye! Have a great day!";
        case "thank you":
        case "thanks":
            return "You're welcome! If you have any more questions, feel free to ask.";
        case "can you help me?":
            return "Of course! What do you need help with?";
        case "how are you?":
            return "I'm just a bot, but I'm here to help you!";
        case "what's up?":
            return "Not much! Just here to assist you with your questions.";
        case "application deadline":
            return "The application deadline is December 15.";
        case "admission requirements":
            return "You need to submit your transcripts, letters of recommendation, and a personal statement.";
        case "contact info":
            return "You can contact us at admissions@example.com or call us at 123-456-7890.";
        case "program details":
            return "We offer undergraduate, graduate, and doctoral programs in various fields.";
        case "scholarships":
            return "We provide various scholarships based on merit and financial need. Visit our website for more details.";
        case "application status":
            return "You can check your application status by logging into your account on our website.";
        case "tuition fees":
            return "Tuition fees vary by program. Please visit our website for detailed information on each program.";
        case "campus facilities":
            return "Our campus has state-of-the-art facilities, including libraries, laboratories, and recreational centers.";
        case "student life":
            return "Student life at our institution is vibrant, with various clubs, activities, and events to engage in.";
        case "international students":
            return "We welcome international students and offer resources to help them adapt to life in our community.";
        case "frequently asked questions":
            return "You can find answers to common questions on our FAQ page on the website.";
        case "events and workshops":
            return "Check our events calendar for upcoming workshops, seminars, and events.";
        case "financial aid":
            return "We offer financial aid options, including grants and loans. Please visit our financial aid page for more details.";
        default:
            return "Sorry, I don't understand the question. Please try asking something else.";
            }
        }
    }
}
