package com.example.dataService.service;

import com.example.dataService.dto.GenreReportDTO;
import com.example.dataService.dto.TopMoviesDTO;
import com.example.dataService.entity.Movie;
import com.example.dataService.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;

    public List<Movie> getByTitle(String title) {
        return movieRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Movie> getByGenre(String genre) {
        return movieRepository.findByGenre(genre);
    }

    public List<TopMoviesDTO> getTopNewMovies() {
        return movieRepository.findTopFiveNewMovie();
    }

    public List<GenreReportDTO> getGenreReport() {
        return movieRepository.findCountMoviesByGenre();
    }
}
