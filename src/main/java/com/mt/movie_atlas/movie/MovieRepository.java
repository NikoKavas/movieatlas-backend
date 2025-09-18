package com.mt.movie_atlas.movie;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Integer> {

    Optional<Movie> findById(Integer id);

    List<Movie> findByTitleContainingIgnoreCase(String title);

    List<Movie> findByReleaseDateBetween(LocalDate startDate, LocalDate endDate);

    List<Movie> findByReleaseDateAfter(LocalDate startDate);

    List<Movie> findByVoteAvgGreaterThan(Double voteAvg);

    List<Movie> findByGenresContainingIgnoreCase(String genre);

    List<Movie> findByKeywordsContainingIgnoreCase(String keywords);

    List<Movie> findByGenresContainingIgnoreCaseAndVoteAvgGreaterThan(String genre, Double voteAvg);

    Optional<Movie> findByTitle(String title);
}
