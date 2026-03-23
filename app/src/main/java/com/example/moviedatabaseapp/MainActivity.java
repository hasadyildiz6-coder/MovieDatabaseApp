package com.example.moviedatabaseapp;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerViewMovies;
    private MovieAdapter movieAdapter;
    private List<Movie> movieList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerViewMovies = findViewById(R.id.recyclerViewMovies);
        recyclerViewMovies.setLayoutManager(new LinearLayoutManager(this));

        try {
            movieList = JsonUtils.loadMoviesFromJson(this);

            if (movieList == null || movieList.isEmpty()) {
                Toast.makeText(this, "No movies found or file could not be loaded", Toast.LENGTH_LONG).show();
            } else {
                movieAdapter = new MovieAdapter(movieList);
                recyclerViewMovies.setAdapter(movieAdapter);
            }

        } catch (Exception e) {
            Toast.makeText(this, "An error occurred while loading movies", Toast.LENGTH_LONG).show();
        }
    }
}