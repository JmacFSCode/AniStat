import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class DataManager {

    private File data;

    public DataManager() throws IOException{
        this(new File(".txt/MyData.txt"));
    }

    public DataManager(File _data) throws IOException {

        data = _data;

        File folder = data.getAbsoluteFile().getParentFile();

        if (!folder.isDirectory() && !folder.mkdirs()) {
            throw new IOException("Unable to create data directory.");
        }

        if (!data.isFile() && !data.createNewFile()) {
            throw new IOException("Unable to create data file.");
        }
    }
    

    // Loads data into the <Anime> ArrayList
    public ArrayList<Anime> loadData() throws FileNotFoundException{

        ArrayList<Anime> loadedList = new ArrayList<>();

        try(Scanner read = new Scanner(data)){

            while(read.hasNextLine()){
                String line = read.nextLine();
                String[] parts = line.split(" \\| ", 4);

                if (parts.length != 2 && parts.length != 4) {
                    System.out.println("Invalid entry: " + line);
                    continue;
                }

                String title = parts[0].trim();
                String status = parts[1].trim();

                if (parts.length == 2) {
                    loadedList.add(new Anime(title, status));
                }
                else {
                    try {
                        double rating = Double.parseDouble(parts[2].trim());
                        String description = parts[3].trim();

                        loadedList.add(new Anime(title, status, rating, description));

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid rating: " + line);
                    }
                }
            }
        }
        

        return loadedList;
    }

    // Updates the watchlist data file
    public void saveData(ArrayList<Anime> list) throws FileNotFoundException{
        try(PrintWriter update = new PrintWriter(data)){

            for(Anime anime : list){
                update.println(anime.getTitle() + " | " + anime.getWatchStatus() + " | " + anime.getRating() + " | " + anime.getDescription());
            }

        }
    }
}
