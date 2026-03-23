package com.example.quote;

import android.util.Log;
import android.widget.TextView;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiThread extends Thread {

    String apiUrl;
    TextView textView;

    public ApiThread(String apiUrl, TextView textView) {
        this.apiUrl = apiUrl;
        this.textView = textView;
    }

    @Override
    public void run() {
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();
            InputStream inputStream = connection.getInputStream();
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(inputStream)
            );
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            JSONObject jsonObject = new JSONObject(response.toString());
            String quote = jsonObject.getString("quote");
            String author = jsonObject.getString("author");

            String result = quote + " - ( " + author + " )";
            textView.post(() -> textView.setText(result));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

