package MusicApp.TimeCalculator;

public class Filter {

    private String filter;

    
    public void viewFilter(Classification classification){
        if(classification.getClassification()>=4){
            System.out.println("One of the favorites");
        } else if (classification.getClassification()>= 2) {
            System.out.println("Worth it ");
        }
        else {
            System.out.println("Watch it");
        }
    }
    
    
}
