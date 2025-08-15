package service;

import model.Movie;

public interface MovieService{
    void add(Movie movie);

    void updateTitleById(Long id,String newTitle);
    void updateRatingById(Long id, Double newRating);
}
