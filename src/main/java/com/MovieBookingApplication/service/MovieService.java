package com.MovieBookingApplication.service;

import com.MovieBookingApplication.Dto.MovieDto;
import com.MovieBookingApplication.Entity.Movie;
import com.MovieBookingApplication.Repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    public Movie addMovie(MovieDto movieDto){
        Movie movie=new Movie();
        movie.setName(movieDto.getName());
        movie.setDescription(movieDto.getDescription());
        movie.setGenre(movieDto.getGenre());
        movie.setReleaseDate(movieDto.getReleaseDate());
        movie.setDuration(movieDto.getDuration());
        movie.setLanguage(movieDto.getLanguage());

        return movieRepository.save(movie);
    }
    public List<Movie>getAllMovies(){
        return movieRepository.findAll();
    }
    public List<Movie>getMoviesByGenre(String genre){
     Optional<List<Movie>>listOfMovieBox= movieRepository.findByGenre(genre);
     if (listOfMovieBox.isPresent()){
         return listOfMovieBox.get();
     }
     else throw new RuntimeException("No movie found for genre "+genre);
    }
    public List<Movie>getMoviesByLanguage(String language){
        Optional<List<Movie>>listOfMovieBox= movieRepository.findByLanguage(language);
        if (listOfMovieBox.isPresent()){
            return listOfMovieBox.get();
        }
        else throw new RuntimeException("No movie found of language "+language);
    }

    public Movie getMovieByTitle(String title){

        Optional<Movie> movieBox = movieRepository.findByName(title);
        if (movieBox.isPresent()){
            return movieBox.get();
        }
        else throw new RuntimeException("No movie found for the title "+title);
    }
    public Movie updateMovie(Long id,MovieDto movieDto){
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No Movie Found For the id "+id));

         movie.setName(movieDto.getName());
         movie.setDescription(movieDto.getDescription());
         movie.setGenre(movieDto.getGenre());
         movie.setReleaseDate(movieDto.getReleaseDate());
         movie.setDuration(movieDto.getDuration());
         movie.setLanguage(movieDto.getLanguage());

         return movieRepository.save(movie);
    }
    public void deleteMovie(Long id){
        movieRepository.deleteById(id);
    }



}
