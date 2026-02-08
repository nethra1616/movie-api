package com.example.movieapi.repository;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.movieapi.model.Movie;

@Repository
public class MovieRepository {

    private static List<Movie> movies = new ArrayList<>();

    public Optional<Movie> getMovieById(int id) {
        return movies.stream()
                .filter(movie -> movie.getId() == id) 
                .findFirst();
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
    }
}








