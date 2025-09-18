package org.example;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public class SimpleApiExperiments {
    public static void getAllItems() {
        try {
            URI uri = new URI("https://apichallenges.eviltester.com/simpleapi/items");
            URL url = uri.toURL();
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            int status = connection.getResponseCode();
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            System.out.println("GET All Items");
            System.out.println("HTTP Status: " + status);
            System.out.println("Response: " + response);
        } catch (Exception e) {
            System.out.println("Error in GET All Items: " + e.getMessage());
        }
    }

    public static String getRandomIsbn() {
        try {
            URI uri = new URI("https://apichallenges.eviltester.com/simpleapi/randomisbn");
            URL url = uri.toURL();
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            int status = connection.getResponseCode();
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            System.out.println("GET Random ISBN");
            System.out.println("HTTP Status: " + status);
            System.out.println("Response: " + response);
            // Extract ISBN from response (assume {"isbn13":"..."})
            String respStr = response.toString();
            int idx = respStr.indexOf("isbn13");
            if (idx != -1) {
                int start = respStr.indexOf(':', idx) + 2;
                int end = respStr.indexOf('"', start);
                return respStr.substring(start, end);
            }
        } catch (Exception e) {
            System.out.println("Error in GET Random ISBN: " + e.getMessage());
        }
        return null;
    }

    public static void createItem(String isbn) {
        try {
            String jsonInput = String.format("{\"type\":\"book\",\"isbn13\":\"%s\",\"price\":5.99,\"numberinstock\":5}", isbn);
            URI uri = new URI("https://apichallenges.eviltester.com/simpleapi/items");
            URL url = uri.toURL();
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setDoOutput(true);
            DataOutputStream out = new DataOutputStream(connection.getOutputStream());
            out.writeBytes(jsonInput);
            out.flush();
            out.close();
            int status = connection.getResponseCode();
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            System.out.println("POST Create Item");
            System.out.println("HTTP Status: " + status);
            System.out.println("Response: " + response);
        } catch (Exception e) {
            System.out.println("Error in POST Create Item: " + e.getMessage());
        }
    }

    public static void updateItem(String isbn) {
        try {
            String jsonInput = String.format("{\"type\":\"book\",\"isbn13\":\"%s\",\"price\":7.99,\"numberinstock\":10}", isbn);
            URI uri = new URI("https://apichallenges.eviltester.com/simpleapi/items");
            URL url = uri.toURL();
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("PUT");
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setDoOutput(true);
            DataOutputStream out = new DataOutputStream(connection.getOutputStream());
            out.writeBytes(jsonInput);
            out.flush();
            out.close();
            int status = connection.getResponseCode();
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            System.out.println("PUT Update Item");
            System.out.println("HTTP Status: " + status);
            System.out.println("Response: " + response);
        } catch (Exception e) {
            System.out.println("Error in PUT Update Item: " + e.getMessage());
        }
    }

    public static void deleteItem(String isbn) {
        try {
            URI uri = new URI("https://apichallenges.eviltester.com/simpleapi/items/" + isbn);
            URL url = uri.toURL();
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("DELETE");
            int status = connection.getResponseCode();
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            System.out.println("DELETE Item");
            System.out.println("HTTP Status: " + status);
            System.out.println("Response: " + response);
        } catch (Exception e) {
            System.out.println("Error in DELETE Item: " + e.getMessage());
        }
    }
}

