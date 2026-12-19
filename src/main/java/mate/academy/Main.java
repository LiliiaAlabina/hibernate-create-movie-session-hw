package mate.academy;

import java.time.LocalDateTime;
import mate.academy.lib.Injector;
import mate.academy.model.CinemaHall;
import mate.academy.model.Movie;
import mate.academy.model.MovieSession;
import mate.academy.service.CinemaHallService;
import mate.academy.service.MovieService;
import mate.academy.service.MovieSessionService;

public class Main {
    private static final Injector injector = Injector.getInstance("mate.academy");

    public static void main(String[] args) {
        MovieService movieService = (MovieService) injector.getInstance(MovieService.class);

        Movie fastAndFurious = new Movie("Fast and Furious");
        fastAndFurious.setDescription("An action film about street racing, heists, and spies.");
        Movie theDarkKnight = new Movie("The Dark Knight");
        theDarkKnight.setDescription("Batman, Lieutenant Gordon, and District Attorney Harvey Dent "
                + "confront the chaotic criminal mastermind known as the Joker.");

        movieService.add(fastAndFurious);
        movieService.add(theDarkKnight);
        System.out.println(movieService.get(fastAndFurious.getId()));
        movieService.getAll().forEach(System.out::println);

        CinemaHall hallNumberOne = new CinemaHall();
        hallNumberOne.setCapacity(80);
        hallNumberOne.setDescription("Hall number One");

        CinemaHall hallNumberTwo = new CinemaHall();
        hallNumberTwo.setCapacity(150);
        hallNumberTwo.setDescription("Hall number two");

        CinemaHallService cinemaHallService =
                (CinemaHallService) injector.getInstance(CinemaHallService.class);
        cinemaHallService.add(hallNumberOne);
        cinemaHallService.add(hallNumberTwo);
        System.out.println(cinemaHallService.get(hallNumberTwo.getId()));
        cinemaHallService.getAll().forEach(System.out::println);

        LocalDateTime sessionTime = LocalDateTime.of(2026, 12, 20, 18, 30);
        MovieSession sessionOne = new MovieSession();
        sessionOne.setMovie(fastAndFurious);
        sessionOne.setCinemaHall(hallNumberOne);
        sessionOne.setLocalDateTime(sessionTime);

        MovieSessionService movieSessionService =
                (MovieSessionService) injector.getInstance(MovieSessionService.class);
        movieSessionService.add(sessionOne);
        System.out.println(movieSessionService.get(sessionOne.getId()));
        movieSessionService.findAvailableSessions(fastAndFurious.getId(), sessionTime.toLocalDate())
                .forEach(System.out::println);
    }
}
