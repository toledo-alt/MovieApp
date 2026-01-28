package MusicApp.classes;

import MusicApp.TimeCalculator.Classification;

public class Movie extends Title  implements Classification {

    private String director;


    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    @Override
    public int getClassification() {
        return (int) movieRate()/2;
    }
}
