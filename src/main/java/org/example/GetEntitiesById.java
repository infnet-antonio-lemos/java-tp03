package org.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public class GetEntitiesById {
    public static void getEntities() {
        System.out.println("\nEX 02 - Get Entities By ID (1 to 8)");
        for (int id = 1; id <= 8; id++) {
            try {
                URI uri = new URI("https://apichallenges.eviltester.com/sim/entities/" + id);
                URL url = uri.toURL();
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");

                int status = connection.getResponseCode();
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream())
                );
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();

                System.out.println("Entity ID: " + id);
                System.out.println("HTTP Status: " + status);
                System.out.println("Response: " + response);
                System.out.println("-----------------------------");
            } catch (Exception e) {
                System.out.println("Error for entity ID " + id + ": " + e.getMessage());
            }
        }
    }

    public static void getEntityById(int id) {
        try {
            URI uri = new URI("https://apichallenges.eviltester.com/sim/entities/" + id);
            URL url = uri.toURL();
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            int status = connection.getResponseCode();
            System.out.println("Entity ID: " + id);
            System.out.println("HTTP Status: " + status);
            if (status == 404) {
                System.out.println("Entity not found (ID: " + id + ").");
            } else {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream())
                );
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();
                System.out.println("Response: " + response);
            }
            System.out.println("-----------------------------");
        } catch (Exception e) {
            System.out.println("Error for entity ID " + id + ": " + e.getMessage());
        }
    }

    public static void getEntitiesWithParams(String categoria, int limite) {
        try {
            String baseUrl = "https://apichallenges.eviltester.com/sim/entities";
            String urlWithParams = baseUrl + "?categoria=" + categoria + "&limite=" + limite;
            URI uri = new URI(urlWithParams);
            URL url = uri.toURL();
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            int status = connection.getResponseCode();
            System.out.println("Final URL: " + urlWithParams);
            System.out.println("HTTP Status: " + status);
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream())
            );
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            System.out.println("Response: " + response);
            System.out.println("-----------------------------");
        } catch (Exception e) {
            System.out.println("Error with URL params: " + e.getMessage());
        }
    }
}
