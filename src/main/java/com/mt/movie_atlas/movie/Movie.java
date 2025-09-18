package com.mt.movie_atlas.movie;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name="movies")
public class Movie {

    @Id
    @Column(name = "id", unique = true)
    private Integer id;

    @Column(columnDefinition = "TEXT")
    private String title;

    @Column(name = "vote_average")
    private Double voteAvg;

    @Column(name = "vote_count")
    private Double voteCount;

    @Column(name = "release_date")
    private LocalDate releaseDate;
    private Long revenue;
    private Integer runtime;

    @Column(name = "backdrop_path")
    private String backdropPath;
    private String language;

    @Column(columnDefinition = "TEXT")
    private String overview;

    @Column(name = "poster_path", columnDefinition = "TEXT")
    private String posterPath;

    @Column(columnDefinition = "TEXT")
    private String tagline;
    private String genres;

    @Column(name = "production_companies", columnDefinition = "TEXT")
    private String productionCompanies;

    @Column(columnDefinition = "TEXT")
    private String keywords;

    public Movie() {
    }

    public Movie(Integer id, String title, Double voteAvg, Double voteCount, LocalDate releaseDate, Long revenue, Integer runtime, String backdropPath, String language, String overview, String posterPath, String tagline, String genres, String productionCompanies, String keywords) {
        this.id = id;
        this.title = title;
        this.voteAvg = voteAvg;
        this.voteCount = voteCount;
        this.releaseDate = releaseDate;
        this.revenue = revenue;
        this.runtime = runtime;
        this.backdropPath = backdropPath;
        this.language = language;
        this.overview = overview;
        this.posterPath = posterPath;
        this.tagline = tagline;
        this.genres = genres;
        this.productionCompanies = productionCompanies;
        this.keywords = keywords;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Double getVoteAvg() {
        return voteAvg;
    }

    public void setVoteAvg(Double voteAvg) {
        this.voteAvg = voteAvg;
    }

    public Double getVoteCount() {
        return voteCount;
    }

    public void setVoteCount(Double voteCount) {
        this.voteCount = voteCount;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public Long getRevenue() {
        return revenue;
    }

    public void setRevenue(Long revenue) {
        this.revenue = revenue;
    }

    public Integer getRuntime() {
        return runtime;
    }

    public void setRuntime(Integer runtime) {
        this.runtime = runtime;
    }

    public String getBackdropPath() {
        return backdropPath;
    }

    public void setBackdropPath(String backdropPath) {
        this.backdropPath = backdropPath;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getOverview() {
        return overview;
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public String getPosterPath() {
        return posterPath;
    }

    public void setPosterPath(String posterPath) {
        this.posterPath = posterPath;
    }

    public String getTagline() {
        return tagline;
    }

    public void setTagline(String tagline) {
        this.tagline = tagline;
    }

    public String getGenres() {
        return genres;
    }

    public void setGenres(String genres) {
        this.genres = genres;
    }

    public String getProductionCompanies() {
        return productionCompanies;
    }

    public void setProductionCompanies(String productionCompanies) {
        this.productionCompanies = productionCompanies;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }
}
