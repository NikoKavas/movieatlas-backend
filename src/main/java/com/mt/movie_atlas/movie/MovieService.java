package com.mt.movie_atlas.movie;

import com.mt.movie_atlas.movie.dto.UpdateMovieDto;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MovieService {
    private final MovieRepository movieRepository;

    @Autowired
    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<Movie> getMovies() {
        return movieRepository.findAll();
    }

    public Optional<Movie> getMoviesById(Integer id) {
        return movieRepository.findById(id);
    }

    public List<Movie> getMoviesByTitle(String title) {
        return movieRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Movie> getMoviesByGenre(String genre) {
        return movieRepository.findByGenresContainingIgnoreCase(genre);
    }

    public List<Movie> getMoviesByVoteAvgGreaterThan(Double voteAvg) {
        return movieRepository.findByVoteAvgGreaterThan(voteAvg);
    }

    public List<Movie> getMoviesByKeywords(String keywords){
        return movieRepository.findByKeywordsContainingIgnoreCase(keywords);
    }

    public List<Movie> getMoviesByGenresAndVoteAvgGreaterThan(String genre, Double voteAvg) {
        return movieRepository.findByGenresContainingIgnoreCaseAndVoteAvgGreaterThan(genre, voteAvg);
    }

    public Movie addMovie(Movie movie) {
        movieRepository.save(movie);
        return movie;
    }

    public Movie updateMovie(Integer id, UpdateMovieDto dto) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        if (dto.getTitle() != null) {
            movie.setTitle(dto.getTitle());
        }
        if (dto.getVoteAvg() != null) {
            movie.setVoteAvg(dto.getVoteAvg());
        }
        if (dto.getGenres() != null) {
            movie.setGenres(dto.getGenres());
        }
        if (dto.getKeywords() != null) {
            movie.setKeywords(dto.getKeywords());
        }
        return movieRepository.save(movie);
    }

    @Transactional
    public void deleteMovie(Integer id) {
        movieRepository.deleteById(id);
    }
}
