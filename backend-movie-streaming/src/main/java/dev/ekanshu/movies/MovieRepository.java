package dev.ekanshu.movies;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import org.bson.types.ObjectId;
import java.util.*;

@Repository

public interface MovieRepository extends MongoRepository<Movie,ObjectId>{
    Optional<Movie> findMovieByImdbId(String imdbId);
}