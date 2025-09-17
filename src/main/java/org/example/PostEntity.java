package org.example;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public class PostEntity {
    public static void createEntity() {
        try {
            String jsonInput = "{\"name\": \"aluno\"}";
            URI uri = new URI("https://apichallenges.eviltester.com/sim/entities");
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

            System.out.println("HTTP Status: " + status);
            System.out.println("Response: " + response);

            String respStr = response.toString();
            int idIndex = respStr.indexOf("\"id\":");
            if (idIndex != -1) {
                int start = idIndex + 5;
                int end = respStr.indexOf(',', start);
                if (end == -1) end = respStr.indexOf('}', start);
                String id = respStr.substring(start, end).replaceAll("[^0-9]", "").trim();
                System.out.println("Generated ID: " + id);
            }
        } catch (Exception e) {
            System.out.println("Error in POST: " + e.getMessage());
        }
    }
}

