import MusicApp.TimeCalculator.Calculator;
import MusicApp.TimeCalculator.Filter;
import MusicApp.classes.Ep;
import MusicApp.classes.Movie;
import MusicApp.classes.Series;
import MusicApp.classes.Title;


public class Main {
    public static void main(String[] args) {

        Movie movie = new Movie();
        movie.setName("The Batman");
        movie.setYearOfRealese(2022);
        movie.setDurationMinutes(120);
        movie.dataSheet();
        movie.setRateSum(10);
        movie.setTotalOfRates(1);


        Series serie = new Series();
        serie.setName("Mr robot");
        serie.setSeasons(4);
        serie.setEpSeason(10);
        serie.setMinutesEp(20);

        Calculator calculator = new Calculator();
        calculator.time(movie);
        calculator.time(serie);
        System.out.println(calculator.getTotalTime());

        Filter filter = new Filter();
        filter.viewFilter(movie);

        Ep ep = new Ep();
        ep.setNumber(1);
        ep.setName("Hello, Mr robot");
        ep.setSerie(serie);
        ep.setViewTotal(10000000);
        filter.viewFilter(ep);

    }
}