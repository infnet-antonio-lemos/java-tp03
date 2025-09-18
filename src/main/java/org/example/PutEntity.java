package org.example;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public class PutEntity {
    public static void updateEntity10WithPut() {
        try {
            URI uri = new URI("https://apichallenges.eviltester.com/sim/entities/10");
            URL url = uri.toURL();
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("PUT");
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setDoOutput(true);

            DataOutputStream out = new DataOutputStream(connection.getOutputStream());
            String jsonInput = "{\"name\": \"atualizado\"}";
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

            System.out.println("PUT Update Entity 10");
            System.out.println("HTTP Status: " + status);
            System.out.println("Response: " + response);
        } catch (Exception e) {
            System.out.println("Error in PUT update: " + e.getMessage());
        }
    }
}

