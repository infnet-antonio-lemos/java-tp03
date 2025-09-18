package org.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public class DeleteEntity {
    public static void deleteEntity9() {
        try {
            URI uri = new URI("https://apichallenges.eviltester.com/sim/entities/9");
            URL url = uri.toURL();
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("DELETE");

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

            System.out.println("DELETE Entity 9");
            System.out.println("HTTP Status: " + status);
            System.out.println("Response: " + response);
        } catch (Exception e) {
            System.out.println("Error in DELETE: " + e.getMessage());
        }
    }

    public static void deleteEntity2() {
        try {
            URI uri = new URI("https://apichallenges.eviltester.com/sim/entities/2");
            URL url = uri.toURL();
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("DELETE");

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

            System.out.println("DELETE Entity 2 (should fail)");
            System.out.println("HTTP Status: " + status);
            System.out.println("Response: " + response);
        } catch (Exception e) {
            System.out.println("Error in DELETE entity 2: " + e.getMessage());
        }
    }

    public static void optionsEntities() {
        try {
            URI uri = new URI("https://apichallenges.eviltester.com/sim/entities");
            URL url = uri.toURL();
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("OPTIONS");

            int status = connection.getResponseCode();
            String allowHeader = connection.getHeaderField("Allow");

            System.out.println("OPTIONS /sim/entities");
            System.out.println("HTTP Status: " + status);
            System.out.println("Allow Header: " + allowHeader);
        } catch (Exception e) {
            System.out.println("Error in OPTIONS: " + e.getMessage());
        }
    }
}
