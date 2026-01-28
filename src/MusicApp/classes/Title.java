package MusicApp.classes;

public class Title {

    private String name;
    private int yearOfRealese;
    private  boolean plan;
    private  double rateSum;
    private int totalOfRates;
    private int durationMinutes;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYearOfRealese() {
        return yearOfRealese;
    }

    public void setYearOfRealese(int yearOfRealese) {
        this.yearOfRealese = yearOfRealese;
    }

    public boolean isPlan() {
        return plan;
    }

    public void setPlan(boolean plan) {
        this.plan = plan;
    }

    public double getRateSum() {
        return rateSum;
    }

    public void setRateSum(double rateSum) {
        this.rateSum = rateSum;
    }

    public int getTotalOfRates() {
        return totalOfRates;
    }

    public void setTotalOfRates(int totalOfRates) {
        this.totalOfRates = totalOfRates;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public void dataSheet(){

        System.out.println("Name: "+ name);
        System.out.println("Year: "+yearOfRealese);
        System.out.println("Rate: "+ rateSum);
        System.out.println("Total of Rates: "+ totalOfRates);
        System.out.println("Duration: "+durationMinutes);

    }

    public void rateTheMovie(double rate){
        rateSum+= rate;
        totalOfRates++;
    }
    public int movieRate(){
        return (int) (rateSum/totalOfRates);
    }

}
