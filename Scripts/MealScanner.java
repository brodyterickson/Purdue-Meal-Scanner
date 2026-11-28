import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MealScanner {

    private static final String BASE_URL = "https://api.hfs.purdue.edu/menus/v2";
//#region Json Parsing
    public static String fetchMenuJson(String location, String dateStr) throws IOException, InterruptedException {
        String encodedLocation = location.trim().replace(" ", "%20");
        String endpoint = String.format("%s/locations/%s/%s", BASE_URL, encodedLocation, dateStr.trim());

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endpoint))
                .header("Accept", "application/json")
                .timeout(Duration.ofSeconds(15))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new IOException("HTTP " + response.statusCode() + " from Purdue Dining API");
        }
        return response.body();
    }

    private static String extractStringField(String json, String fieldName) {
        Pattern pattern = Pattern.compile("\"" + Pattern.quote(fieldName) + "\"\\s*:\\s*\"([^\"]*)\"");
        Matcher matcher = pattern.matcher(json);
        return matcher.find() ? matcher.group(1) : "";
    }

    private static boolean extractBooleanField(String json, String fieldName) {
        Pattern pattern = Pattern.compile("\"" + Pattern.quote(fieldName) + "\"\\s*:\\s*(true|false)", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(json);
        return matcher.find() && Boolean.parseBoolean(matcher.group(1));
    }

    private static List<String> getMealsList(String json, String keyName, String foodType) {
        List<String> values = new ArrayList<>();
        Pattern pattern = Pattern.compile("\"" + Pattern.quote(keyName) + "\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\"");
        Matcher matcher = pattern.matcher(json);
        while (matcher.find()) {
            if(matcher.group(1).equals("Coconut") || 
                matcher.group(1).equals("Eggs") || 
                matcher.group(1).equals("Fish") || 
                matcher.group(1).equals("Gluten") || 
                matcher.group(1).equals("Milk") || 
                matcher.group(1).equals("Peanuts") || 
                matcher.group(1).equals("Sesame") || 
                matcher.group(1).equals("Shellfish") || 
                matcher.group(1).equals("Soy") || 
                matcher.group(1).equals("Tree Nuts") || 
                matcher.group(1).equals("Vegetarian") || 
                matcher.group(1).equals("Vegan") || 
                matcher.group(1).equals("Wheat")) {
                continue;
            }
            String name = matcher.group(1);

            if(name.equals("Breakfast") || 
                name.equals("Lunch") || 
                name.equals("Dinner") || 
                name.equals("Brunch")){
                values.add("Period: " + name);
            }
            if(name.contains((foodType))){
                values.add(" - " + name);
            }
        }
        return values;
    }
//#endregion

    public static void displayMenu(String json, String location, String dateStr, String foodType) {
        boolean available = extractBooleanField(json, "IsPublished");
        String reportedDate = extractStringField(json, "Date");
        String displayDate = reportedDate;

        System.out.println(location + " (" + displayDate + ")");
        if (!available) {
            System.out.println("No menu available for this location and date.");
            return;
        }

        List<String> meals = getMealsList(json, "Name", foodType);
        if (meals.isEmpty()) {
            System.out.println("No meals found for the specified food type.");
            return;
        }
        
        for (String meal : meals) {
            System.out.println(meal);
        }
    }
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter dining location (Windsor, Wiley, Ford, Earhart, Hillenbrand - Blank for all): ");
            String location = scanner.nextLine();

            System.out.print("Enter date (YYYY-MM-DD - Blank for today): ");
            String dateInput = scanner.nextLine();
            if (dateInput.isEmpty()) {
                dateInput = LocalDate.now().toString();
            }

            System.out.print("Enter food type (Pizza, Chicken, etc. - Blank for all): ");
            String foodType = scanner.nextLine();

            if(location.isEmpty()){
                String json = fetchMenuJson("Windsor", dateInput);
                displayMenu(json, "Windsor", dateInput, foodType);
                json = fetchMenuJson("Wiley", dateInput);
                displayMenu(json, "Wiley", dateInput, foodType);
                json = fetchMenuJson("Ford", dateInput);
                displayMenu(json, "Ford", dateInput, foodType);
                json = fetchMenuJson("Earhart", dateInput);
                displayMenu(json, "Earhart", dateInput, foodType);
                json = fetchMenuJson("Hillenbrand", dateInput);
                displayMenu(json, "Hillenbrand", dateInput, foodType);
            }
            else{
                String json = fetchMenuJson(location, dateInput);
            displayMenu(json, location, dateInput, foodType);
            }

            
        } catch (IOException e) {
            System.err.println("I/O or HTTP error: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Request interrupted: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid URL or input: " + e.getMessage());
        }
    }
}
