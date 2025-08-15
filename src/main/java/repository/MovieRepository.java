package repository;

import base.repository.BaseRepository;
import model.Movie;
import org.glassfish.jaxb.core.v2.model.core.ID;

public interface MovieRepository extends BaseRepository<Movie,Long> {
    void updateTitleById(Long id,String newTitle);
    void updateRatingById(Long id, Double newRating);
}
