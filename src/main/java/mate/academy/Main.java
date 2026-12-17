package mate.academy;

import java.time.LocalDate;
import java.time.LocalDateTime;
import mate.academy.dao.CinemaHallDao;
import mate.academy.dao.MovieDao;
import mate.academy.dao.MovieSessionDao;
import mate.academy.dao.impl.CinemaHallDaoImpl;
import mate.academy.dao.impl.MovieDaoImpl;
import mate.academy.dao.impl.MovieSessionDaoImpl;
import mate.academy.model.CinemaHall;
import mate.academy.model.Movie;
import mate.academy.model.MovieSession;
import mate.academy.service.CinemaHallService;
import mate.academy.service.MovieService;
import mate.academy.service.MovieSessionService;
import mate.academy.service.impl.CinemaHallServiceImpl;
import mate.academy.service.impl.MovieServiceImpl;
import mate.academy.service.impl.MovieSessionServiceImpl;
import mate.academy.util.HibernateUtil;
import org.hibernate.SessionFactory;

public class Main {
    public static void main(String[] args) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

        MovieDao movieDao = new MovieDaoImpl(sessionFactory);
        Movie fastAndFurious = new Movie("Fast and Furious");
        fastAndFurious.setDescription("An action film about street racing, heists, and spies.");
        Movie theDarkKnight = new Movie("The Dark Knight");
        theDarkKnight.setDescription("Batman, Lieutenant Gordon, and District Attorney "
                + " Harvey Dent confront the chaotic criminal mastermind known as the Joker.");
        MovieService movieService = new MovieServiceImpl(movieDao);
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
        CinemaHallDao cinemaHallDao = new CinemaHallDaoImpl(sessionFactory);
        CinemaHallService cinemaHallService = new CinemaHallServiceImpl(cinemaHallDao);
        cinemaHallService.add(hallNumberOne);
        cinemaHallService.add(hallNumberTwo);
        System.out.println(cinemaHallService.get(hallNumberTwo.getId()));
        movieService.getAll().forEach(System.out::println);

        MovieSession firstSession = new MovieSession();
        firstSession.setMovie(fastAndFurious);
        firstSession.setCinemaHall(hallNumberOne);
        firstSession.setLocalDateTime(LocalDateTime.of(2026, 12, 20, 18, 30));
        MovieSession secondSession = new MovieSession();
        secondSession.setMovie(theDarkKnight);
        secondSession.setCinemaHall(hallNumberTwo);
        secondSession.setLocalDateTime(LocalDateTime.of(2026, 12, 20, 21, 0));
        MovieSessionDao movieSessionDao = new MovieSessionDaoImpl(sessionFactory);
        MovieSessionService movieSessionService = new MovieSessionServiceImpl(movieSessionDao);
        movieSessionService.add(firstSession);
        movieSessionService.add(secondSession);
        System.out.println(movieSessionService.get(firstSession.getId()));
        LocalDate targetDate = LocalDate.of(2026, 12, 20);
        movieSessionService.findAvailableSessions(2L, targetDate).forEach(System.out::println);
    }
}
