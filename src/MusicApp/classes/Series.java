package MusicApp.classes;

import MusicApp.TimeCalculator.Classification;

public class Series extends Title  {

    private int seasons;
    private int epSeason;
    private boolean onAir;
    private int minutesEp;


    @Override
    public int getDurationMinutes() {
        return seasons*epSeason*minutesEp;
    }

    public int getSeasons() {
        return seasons;
    }

    public void setSeasons(int seasons) {
        this.seasons = seasons;
    }

    public int getMinutesEp() {
        return minutesEp;
    }

    public void setMinutesEp(int minutesEp) {
        this.minutesEp = minutesEp;
    }

    public boolean isOnAir() {
        return onAir;
    }

    public void setOnAir(boolean onAir) {
        this.onAir = onAir;
    }

    public int getEpSeason() {
        return epSeason;
    }

    public void setEpSeason(int epSeason) {
        this.epSeason = epSeason;
    }


}
