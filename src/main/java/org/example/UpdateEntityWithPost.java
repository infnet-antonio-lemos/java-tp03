package org.example;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public class UpdateEntityWithPost {
    public static void updateEntity10() {
        try {
            String jsonInput = "{\"name\": \"atualizado\"}";
            URI uri = new URI("https://apichallenges.eviltester.com/sim/entities/10");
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
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream())
            );
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            System.out.println("POST Update Entity 10");
            System.out.println("HTTP Status: " + status);
            System.out.println("Response: " + response);
        } catch (Exception e) {
            System.out.println("Error in POST update: " + e.getMessage());
        }
    }
}

