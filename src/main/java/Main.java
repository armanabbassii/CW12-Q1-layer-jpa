import model.Movie;
import repository.MovieRepository;
import repository.impl.MovieRepositoryImpl;
import service.MovieService;
import service.impl.MovieServiceImpl;

public class Main {
    public static void main(String[] args) {
        MovieRepository movieRepository = new MovieRepositoryImpl();
        MovieService movieService = new MovieServiceImpl(movieRepository);

        Movie movie = new Movie("Asghar farhadi", "action", 5.5, 2025, " ttttt");
        Movie movie1 = new Movie("Asghar farhadi1", "action", 5.5, 2025, " yyyyyy");

        movieService.add(movie);
        movieService.add(movie1);

        movieService.updateRatingById(1L,8D);
        movieService.updateTitleById(2L,"cccccccccc");



    }
}
