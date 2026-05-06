package com.example.dataService.repository;

import com.example.dataService.dto.GenreReportDTO;
import com.example.dataService.dto.TopMoviesDTO;
import com.example.dataService.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    List<Movie> findByTitleContainingIgnoreCase(String title);

    List<Movie> findByGenre(String genre);

    @Query(value = "SELECT m.id, m.title, m.release_year AS releaseYear, " +
            "m.genre, ROUND(CAST(AVG(r.rating) AS NUMERIC), 1) AS rating FROM movies m " +
            "JOIN reviews r ON r.movie_id = m.id " +
            "GROUP BY m.id, m.title, m.release_year, m.genre " +
            "ORDER BY m.release_year DESC, rating DESC " +
            "LIMIT 5", nativeQuery = true)
    List<TopMoviesDTO> findTopFiveNewMovie();

    @Query(value = "SELECT m.genre, COUNT(m.id) AS countMovies " +
            "FROM movies m " +
            "GROUP BY m.genre", nativeQuery = true)
    List<GenreReportDTO> findCountMoviesByGenre();
}
