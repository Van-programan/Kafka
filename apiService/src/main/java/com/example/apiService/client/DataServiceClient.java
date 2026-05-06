package com.example.apiService.client;

import com.example.apiService.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.List;

@Component
public class DataServiceClient {

    private final RestClient restClient;

    public DataServiceClient(@Value("${data-service.url}") String dataServiceUrl) {
        this.restClient = RestClient.create(dataServiceUrl);
    }

    public List<TopMoviesDTO> getTopNewMovies() {
        return get("/api/movies/top-new-movies", TopMoviesDTO.class);
    }

    public List<GenreReportDTO> getGenreReport() {
        return get("/api/movies/genre-report", GenreReportDTO.class);
    }

    public List<TopReviewersDTO> getTopReviewers() {
        return get("/api/reviews/top-reviewers", TopReviewersDTO.class);
    }

    public List<DailyStatsDTO> getDailyStats() {
        return get("/api/reviews/daily-stats", DailyStatsDTO.class);
    }

    public List<MovieDTO> getByGenre(String genre) {
        return get("/api/movies/filter/genre/" + genre, MovieDTO.class);
    }

    public List<MovieDTO> getByTitle(String title) {
        return get("/api/movies/filter/title/" + title, MovieDTO.class);
    }

    @SuppressWarnings("unchecked")
    private <T> List<T> get(String uri, Class<T> clazz) {
        T[] arr = (T[]) restClient.get().uri(uri)
                .retrieve()
                .body(clazz.arrayType());
        return arr != null ? Arrays.asList(arr) : List.of();
    }
}
