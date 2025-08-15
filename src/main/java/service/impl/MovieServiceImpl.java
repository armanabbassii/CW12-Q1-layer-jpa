package service.impl;

import model.Movie;
import repository.MovieRepository;
import repository.impl.MovieRepositoryImpl;
import service.MovieService;

public class MovieServiceImpl implements MovieService {
    MovieRepository movieRepository;

    public MovieServiceImpl(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Override
    public void add(Movie movie) {

        movieRepository.add(movie);
        System.out.println("movie added");
    }

    @Override
    public void updateTitleById(Long id, String newTitle) {
        movieRepository.updateTitleById(id, newTitle);
        System.out.println("updateTitleById");
    }

    @Override
    public void updateRatingById(Long id, Double newRating) {
        movieRepository.updateRatingById(id, newRating);
        System.out.println("updateRatingById");

    }
}
