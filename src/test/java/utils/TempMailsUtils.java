package utils;

import java.io.IOException;
import java.util.Random;
import okhttp3.*;
import org.json.*;

public class TempMailsUtils {
    private static final OkHttpClient client = new OkHttpClient();
    private static final String DOMAIN = "1secmail.com";

    public static String generateRandomEmail() {
        String login = "user" + new Random().nextInt(100000);
        return login + "@" + DOMAIN;
    }

    public static JSONArray getMessages(String email) throws IOException, InterruptedException {
        String login = email.split("@")[0];
        String domain = email.split("@")[1];
        String url = "https://www.1secmail.com/api/v1/?action=getMessages&login=" + login + "&domain=" + domain;

        Request request = new Request.Builder().url(url).build();
        Response response;

        // Poll for email max 10 times
        for (int i = 0; i < 10; i++) {
            response = client.newCall(request).execute();
            String body = response.body().string();
            JSONArray emails = new JSONArray(body);
            if (emails.length() > 0) return emails;
            Thread.sleep(3000); // wait 3s before retry
        }

        throw new IOException("Email not received within time limit");
    }

    public static String extractVerificationLink(String email, int id) throws IOException {
        String login = email.split("@")[0];
        String domain = email.split("@")[1];
        String url = "https://www.1secmail.com/api/v1/?action=readMessage&login=" + login + "&domain=" + domain + "&id=" + id;

        Request request = new Request.Builder().url(url).build();
        Response response = client.newCall(request).execute();
        String body = response.body().string();
        JSONObject emailJson = new JSONObject(body);
        String html = emailJson.getString("body");

        // Extract link (simplified)
        String link = html.split("href=\"")[1].split("\"")[0];
        return link;
    }
}
