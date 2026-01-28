package MusicApp.classes;

import MusicApp.TimeCalculator.Classification;

public class Ep implements Classification {
    private int number;
    private String name;
    private Series serie;
    private int viewTotal;

    public int getViewTotal() {
        return viewTotal;
    }

    public void setViewTotal(int viewTotal) {
        this.viewTotal = viewTotal;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Series getSerie() {
        return serie;
    }

    public void setSerie(Series serie) {
        this.serie = serie;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    @Override
    public int getClassification() {
        if(viewTotal> 8000){
           return 4;
        }
        else{
            return 2;
        }
    }
}
