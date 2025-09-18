package com.mt.movie_atlas.movie.dto;

public class UpdateMovieDto {
    private String title;
    private Double voteAvg;
    private String genres;
    private String keywords;

    public UpdateMovieDto() {}

    public UpdateMovieDto(String title, Double voteAvg, String genres, String keywords) {
        this.title = title;
        this.voteAvg = voteAvg;
        this.genres = genres;
        this.keywords = keywords;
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

    public String getGenres() {
        return genres;
    }

    public void setGenres(String genres) {
        this.genres = genres;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }
}
