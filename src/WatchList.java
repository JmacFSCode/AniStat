import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;


public class WatchList{

    // Instance Variables
    private DataManager manager;
    private ArrayList<Anime> wL;  

    // Loads data into wL
    public WatchList() throws IOException{
        manager = new DataManager();
        wL = manager.loadData();
    }

    // Secondary wL for testing purposes
    public WatchList(File data) throws IOException{
        manager = new DataManager(data);
        wL = manager.loadData();
    }

    
    // Basic Accessors
    public int size(){
        return wL.size();
    }

    public boolean isEmpty(){
        return wL.isEmpty();
    }

    public boolean containsAnime(String title){
        return findAnime(title) != null;
    }


    // Adds Anime to watchlist
    public void addAnime(String name, String status) throws FileNotFoundException{
        
        Anime anime = findAnime(name);
        if(anime == null){
            anime = new Anime(name, status);
            wL.add(anime);
            manager.saveData(wL);
            System.out.println("Anime Added Successfully!\n");
        }
        else{
            System.out.println("Anime Already In WatchList.");
        }
        
    }

    // Removes Anime From watchlist
    public void remAnime(String name) throws FileNotFoundException{
        
        boolean remove = wL.removeIf(anime -> anime.getTitle().equalsIgnoreCase(name.trim()));

        if(remove){
            System.out.println("Anime Removed Successfully!\n");
            manager.saveData(wL);
        }
        else{
            System.out.println("Removal Unsuccessful.\n");
        }
        

    }

    // Edit an Anime's Watch Status
    public void editStatus(String name, String newStatus) throws FileNotFoundException{
        Anime anime = findAnime(name);

        if (anime != null) {
            anime.setWatchStatus(newStatus);
            manager.saveData(wL);
            System.out.println("Status Updated Successfully!\n");
        }
        else {
            System.out.println("Update Unsuccessful.\n");
        }

    }

    // Edit an Anime's Rating
    public void editRating(String name, double newRating) throws FileNotFoundException{
        
        Anime anime = findAnime(name);

        if (anime != null) {
            anime.setRating(newRating);
            manager.saveData(wL);
            System.out.println("Rating Updated Successfully!\n");
        }
        else {
            System.out.println("Update Unsuccessful.\n");
        }
        

    }

    // Edit an Anime's Description
    public void editDesc(String name, String newDesc) throws FileNotFoundException{
        
        Anime anime = findAnime(name);

        if (anime != null) {
            anime.setDescription(newDesc);
            manager.saveData(wL);
            System.out.println("Description Updated Successfully!\n");
        }
        else {
            System.out.println("Update Unsuccessful.\n");
        }
    }


    // Filters the Watchlist
    public ArrayList<Anime> filterWLTo(ArrayList<Anime> list, int option){

        ArrayList<Anime> filteredWL = new ArrayList<>(list);

        // Filter only Completed
        if(option == 1){         
            filteredWL.removeIf(anime -> !anime.getWatchStatus().equals("COMPLETED"));
        }
        // Filter Only Watching
        else if(option == 2){
             filteredWL.removeIf(anime -> !anime.getWatchStatus().equals("WATCHING"));
        }
        // Filter Only Planning
        else if(option == 3){
             filteredWL.removeIf(anime -> !anime.getWatchStatus().equals("PLAN TO WATCH"));
        }
        else if(option == 4){
             // Brings back watchlist with all statuses; Default
        }
        
        return filteredWL;

    }

    // Sorts the entered Watchlist
    public ArrayList<Anime> sortWLBy(ArrayList<Anime> list ,int option){

        ArrayList<Anime> sortedWL = new ArrayList<>(list);

        // Sorts Alphabetically
        if(option == 1){
            sortedWL.sort((a, b) -> a.getTitle().compareToIgnoreCase(b.getTitle()));
        }
        // Sorts by Newest First
        else if(option == 2){
            Collections.reverse(sortedWL);
        }
        // Sorts by Oldest First
        else if(option == 3){
            // Simply return the watchlist
        }

        return sortedWL;
    }

    // Returns a list that has been filtered & sorted appropriately
    public ArrayList<Anime> organizeWatchList(int sortOption, int filterOption) {

        ArrayList<Anime> filtered = filterWLTo(wL, filterOption);

        ArrayList<Anime> sorted = sortWLBy(filtered, sortOption);

        return sorted;
    }

    
    // Sorts Anime By Ratings Highest to Lowest
    public ArrayList<Anime> rankByRating(){
        ArrayList<Anime> rankings = new ArrayList<>(wL);

        rankings.sort((a, b) -> Double.compare(b.getRating(), a.getRating()));

        return rankings;
    }


    public Anime findAnime(String title) {

        for (Anime anime : wL) {
            if (anime.getTitle().equalsIgnoreCase(title.trim())) {
                return anime;
            }
        }
        return null;
    }
    
    
}
