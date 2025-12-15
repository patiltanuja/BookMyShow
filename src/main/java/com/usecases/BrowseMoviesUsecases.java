package com.usecases;

import com.models.Cinema;
import com.models.Movie;
import com.models.Show;
import com.models.ShowSeat;
import com.repositories.interfaces.CinemaRepository;
import com.repositories.interfaces.MovieRepository;
import com.repositories.interfaces.ShowRepository;
import com.repositories.interfaces.ShowSeatRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrowseMoviesUsecases {
    private final CinemaRepository cinemaRepository;
    private final ShowSeatRepository showSeatRepository;
    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;

    public BrowseMoviesUsecases(CinemaRepository cinemaRepository, ShowSeatRepository showSeatRepository, ShowRepository showRepository, MovieRepository movieRepository) {
        this.cinemaRepository = cinemaRepository;
        this.showSeatRepository = showSeatRepository;
        this.showRepository = showRepository;
        this.movieRepository = movieRepository;
    }

    public List<Cinema> listCinemas() {
        return cinemaRepository.findAll();
    }

    public List<Movie> listMovies() {
        return movieRepository.findAll();
    }

    public List<Show> listShows() {
        return showRepository.findAll();
    }

    public List<ShowSeat> listShowSeats() {
        return showSeatRepository.findAll();
    }
}
