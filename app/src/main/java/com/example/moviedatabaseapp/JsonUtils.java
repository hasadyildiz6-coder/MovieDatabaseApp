package com.example.moviedatabaseapp;

import android.content.Context;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils {

    public static List<Movie> loadMoviesFromJson(Context context) {
        List<Movie> movieList = new ArrayList<>();

        try {
            InputStream inputStream = context.getAssets().open("movies.json");
            int size = inputStream.available();
            byte[] buffer = new byte[size];
            inputStream.read(buffer);
            inputStream.close();

            String jsonString = new String(buffer, "UTF-8");
            JSONArray jsonArray = new JSONArray(jsonString);

            for (int i = 0; i < jsonArray.length(); i++) {
                try {
                    JSONObject movieObject = jsonArray.getJSONObject(i);

                    String title = "Unknown Title";
                    String genre = "Unknown Genre";
                    String poster = "placeholder";
                    int year = 0;

                    // Title check
                    if (movieObject.has("title") && !movieObject.isNull("title")) {
                        String temp = movieObject.getString("title").trim();
                        if (!temp.isEmpty()) {
                            title = temp;
                        }
                    }

                    // Genre check
                    if (movieObject.has("genre") && !movieObject.isNull("genre")) {
                        String temp = movieObject.getString("genre").trim();
                        if (!temp.isEmpty()) {
                            genre = temp;
                        }
                    }

                    // Poster check
                    if (movieObject.has("poster") && !movieObject.isNull("poster")) {
                        String temp = movieObject.getString("poster").trim();
                        if (!temp.isEmpty()) {
                            poster = temp;
                        }
                    }

                    // Year check (handles wrong formats)
                    if (movieObject.has("year") && !movieObject.isNull("year")) {
                        Object yearObject = movieObject.get("year");

                        if (yearObject instanceof Integer) {
                            int temp = (Integer) yearObject;
                            if (temp > 0) year = temp;

                        } else if (yearObject instanceof String) {
                            try {
                                int temp = Integer.parseInt((String) yearObject);
                                if (temp > 0) year = temp;
                            } catch (Exception e) {
                                Log.e("JsonUtils", "Invalid year string at index " + i);
                            }
                        }
                    }

                    Movie movie = new Movie(title, year, genre, poster);
                    movieList.add(movie);

                } catch (Exception e) {
                    Log.e("JsonUtils", "Error parsing item " + i);
                }
            }

        } catch (Exception e) {
            Log.e("JsonUtils", "Error loading JSON file");
        }

        return movieList;
    }
}