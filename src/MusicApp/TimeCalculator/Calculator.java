package MusicApp.TimeCalculator;

import MusicApp.classes.Movie;
import MusicApp.classes.Title;

public class Calculator {

    private int totalTime;


    public void time(Title t){
        totalTime+=t.getDurationMinutes();

    }


    public int getTotalTime() {
        return totalTime;
    }
}
