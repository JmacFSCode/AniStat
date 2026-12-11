import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class WatchListTest {

    @TempDir
    File tempDir;

    private File testFile;
    private WatchList watchlist;

    @BeforeEach
    void setUp() throws IOException{
        
        testFile = new File(tempDir, "TestFile.txt");
        watchlist = new WatchList(testFile);
    }

    @Test
    void testSize()throws IOException{
        
        assertEquals(0, watchlist.size());

        watchlist.addAnime("Naruto", "COMPLETED");
        assertEquals(1, watchlist.size());

        watchlist.addAnime("Bleach", "WATCHING");
        assertEquals(2, watchlist.size());

        watchlist.remAnime("Naruto");
        assertEquals(1, watchlist.size());
    }

    @Test
    void testIsEmpty()throws IOException{
        
        assertTrue(watchlist.isEmpty());
        
        watchlist.addAnime("Naruto", "COMPLETED");
        assertFalse(watchlist.isEmpty());

        watchlist.remAnime("Naruto");
        assertTrue(watchlist.isEmpty());
    }

    @Test
    void testContainsAnime()throws IOException{
        
        assertFalse(watchlist.containsAnime("Naruto"));

        watchlist.addAnime("Naruto", "COMPLETED");

        assertTrue(watchlist.containsAnime("Naruto"));
        assertTrue(watchlist.containsAnime("NARUTO"));

        assertFalse(watchlist.containsAnime("Bleach"));

        watchlist.remAnime("Naruto");
        assertFalse(watchlist.containsAnime("Naruto"));

    }
    

    @Test
    void testAddAnime() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");

        Anime result = watchlist.findAnime("Naruto");

        assertNotNull(result);

        assertEquals("Naruto", result.getTitle());
        assertEquals("COMPLETED", result.getWatchStatus());
        assertEquals(-1.0, result.getRating());
        assertEquals("N/A", result.getDescription());
    }


    @Test
    void testPreventCaseInsenstiveDuplicateAnime() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Naruto", "WATCHING");
        watchlist.addAnime("NARUTO", "WATCHING");

        assertEquals(1, watchlist.size());


        Anime result = watchlist.findAnime("Naruto");

        assertNotNull(result);
        assertEquals("COMPLETED", result.getWatchStatus());

    }


    @Test
    void testPreventCaseInsensitiveDuplicateAnime() throws IOException{
        
        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("NARUTo", "WATCHING");

        assertEquals(1, watchlist.size());

        Anime result = watchlist.findAnime("Naruto");

        assertNotNull(result);
        assertEquals("COMPLETED", result.getWatchStatus());
    }


    @Test
    void testRemoveAnime() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "COMPLETED");

        assertEquals(2, watchlist.size());
        
        watchlist.remAnime("Bleach");

        assertEquals(1, watchlist.size());


        Anime result = watchlist.findAnime("Naruto");
        assertNotNull(result);

        result = watchlist.findAnime("Bleach");
        assertNull(result);
    }

    @Test
    void testRemoveNonExistentAnime() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "COMPLETED");

        assertEquals(2, watchlist.size());

        watchlist.remAnime("AOT");

        assertEquals(2, watchlist.size());

        assertNull(watchlist.findAnime("AOT"));
        assertNotNull(watchlist.findAnime("Naruto"));
        assertNotNull(watchlist.findAnime("Bleach"));
    }

    @Test
    void testFindAnime() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");

        Anime result1 = watchlist.findAnime("Naruto");
        Anime result2 = watchlist.findAnime("Bleach");

        assertNotNull(result1);
        assertNotNull(result2);

        assertEquals("Naruto", result1.getTitle());
        assertEquals("COMPLETED", result1.getWatchStatus());

        assertEquals("Bleach", result2.getTitle());
        assertEquals("WATCHING", result2.getWatchStatus());
    }

    @Test
    void testFindAnimeCaseInsensitive() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");

        Anime result = watchlist.findAnime("NARUTO");

        assertNotNull(result);
        assertEquals("Naruto", result.getTitle());

        result = watchlist.findAnime("bleach");

        assertNotNull(result);
        assertEquals("Bleach", result.getTitle());
    }

    @Test
    void testFindNonExistentAnime() throws IOException{

        assertNull(watchlist.findAnime("Naruto"));

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");

        assertNull(watchlist.findAnime("AOT"));

        watchlist.remAnime("Bleach");

        assertNull(watchlist.findAnime("Bleach"));
        assertNotNull(watchlist.findAnime("Naruto"));
    }

    @Test
    void testEditStatus()throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "PLAN TO WATCH");

        Anime result1 = watchlist.findAnime("Naruto");
        Anime result2 = watchlist.findAnime("Bleach");
        
        assertEquals("COMPLETED", result1.getWatchStatus());
        assertEquals("PLAN TO WATCH", result2.getWatchStatus());

        watchlist.editStatus("Bleach", "WATCHING");

        result1 = watchlist.findAnime("Naruto");
        result2 = watchlist.findAnime("Bleach");

        assertNotNull(result1);
        assertNotNull(result2);

        assertEquals("WATCHING", result2.getWatchStatus());
        assertEquals("Bleach", result2.getTitle());
        assertEquals(-1, result2.getRating());
        assertEquals("N/A", result2.getDescription());


        assertEquals("COMPLETED", result1.getWatchStatus());
        assertEquals("Naruto", result1.getTitle());
        assertEquals(-1, result1.getRating());
        assertEquals("N/A", result1.getDescription());
    }

    @Test
    void testEditRating()throws IOException{
        
        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");

        Anime result1 = watchlist.findAnime("Naruto");
        Anime result2 = watchlist.findAnime("Bleach");
        
        assertEquals(-1, result1.getRating());
        assertEquals(-1, result2.getRating());

        watchlist.editRating("Bleach", 7.5);

        result1 = watchlist.findAnime("Naruto");
        result2 = watchlist.findAnime("Bleach");

        assertNotNull(result1);
        assertNotNull(result2);

        assertEquals(7.5, result2.getRating());
        assertEquals("Bleach", result2.getTitle());
        assertEquals("WATCHING", result2.getWatchStatus());
        assertEquals("N/A", result2.getDescription());

        
        assertEquals(-1, result1.getRating());
        assertEquals("Naruto", result1.getTitle());
        assertEquals("COMPLETED", result1.getWatchStatus());
        assertEquals("N/A", result1.getDescription());
    }

    @Test
    void testEditDesc()throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");

        Anime result1 = watchlist.findAnime("Naruto");
        Anime result2 = watchlist.findAnime("Bleach");
        
        assertEquals("N/A", result1.getDescription());
        assertEquals("N/A", result2.getDescription());

        watchlist.editDesc("Bleach", "Good Fights");

        result1 = watchlist.findAnime("Naruto");
        result2 = watchlist.findAnime("Bleach");

        assertNotNull(result1);
        assertNotNull(result2);

        assertEquals("Good Fights", result2.getDescription());
        assertEquals("Bleach", result2.getTitle());
        assertEquals("WATCHING", result2.getWatchStatus());
        assertEquals(-1, result2.getRating());
        

        assertEquals("N/A", result1.getDescription());
        assertEquals("Naruto", result1.getTitle());
        assertEquals("COMPLETED", result1.getWatchStatus());
        assertEquals(-1, result1.getRating());
    
    }

    @Test
    void testEditNonExistentAnime() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");

        watchlist.editStatus("AOT", "PLAN TO WATCH");
        watchlist.editRating("AOT", 10.0);
        watchlist.editDesc("AOT", "Phenomenal Story");

        assertEquals(2, watchlist.size());

        assertNull(watchlist.findAnime("AOT"));

        Anime result1 = watchlist.findAnime("Naruto");
        Anime result2 = watchlist.findAnime("Bleach");

        assertNotNull(result1);
        assertNotNull(result2);

        assertEquals("Naruto", result1.getTitle());
        assertEquals("COMPLETED", result1.getWatchStatus());
        assertEquals(-1.0, result1.getRating());
        assertEquals("N/A", result1.getDescription());

        assertEquals("Bleach", result2.getTitle());
        assertEquals("WATCHING", result2.getWatchStatus());
        assertEquals(-1.0, result2.getRating());
        assertEquals("N/A", result2.getDescription());

    }

    @Test
    void testEditAnimeCaseInsensitive() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "PLAN TO WATCH");

        watchlist.editStatus("BLEACH", "WATCHING");
        watchlist.editRating("bleach", 7.5);
        watchlist.editDesc("bLeAcH", "Good Fights");

        assertEquals(2, watchlist.size());

        Anime result1 = watchlist.findAnime("Naruto");
        Anime result2 = watchlist.findAnime("Bleach");

        assertNotNull(result1);
        assertNotNull(result2);

        // Verify Naruto remains unchanged
        assertEquals("Naruto", result1.getTitle());
        assertEquals("COMPLETED", result1.getWatchStatus());
        assertEquals(-1.0, result1.getRating());
        assertEquals("N/A", result1.getDescription());

        // Verify Bleach was successfully edited
        assertEquals("Bleach", result2.getTitle());
        assertEquals("WATCHING", result2.getWatchStatus());
        assertEquals(7.5, result2.getRating());
        assertEquals("Good Fights", result2.getDescription());
    }

    @Test
    void testAlphabeticalSort() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "PLAN TO WATCH");

        ArrayList<Anime> result = watchlist.organizeWatchList(1, 4);

        assertEquals(4, result.size());

        assertEquals("AOT", result.get(0).getTitle());
        assertEquals("Bleach", result.get(1).getTitle());
        assertEquals("Death Note", result.get(2).getTitle());
        assertEquals("Naruto", result.get(3).getTitle());
    }

    @Test
    void testNewestFirstSort() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "PLAN TO WATCH");

        ArrayList<Anime> result = watchlist.organizeWatchList(2, 4);

        assertEquals(4, result.size());

        assertEquals("Death Note", result.get(0).getTitle());
        assertEquals("AOT", result.get(1).getTitle());
        assertEquals("Bleach", result.get(2).getTitle());
        assertEquals("Naruto", result.get(3).getTitle());
    }

    @Test
    void testOldestFirstSort() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "PLAN TO WATCH");

        ArrayList<Anime> result = watchlist.organizeWatchList(3, 4);

        assertEquals(4, result.size());

        assertEquals("Naruto", result.get(0).getTitle());
        assertEquals("Bleach", result.get(1).getTitle());
        assertEquals("AOT", result.get(2).getTitle());
        assertEquals("Death Note", result.get(3).getTitle());

    }

    @Test
    void testSortingDoesNotModifyOriginalWatchList() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "PLAN TO WATCH");

        // Perform alphabetical sorting
        watchlist.organizeWatchList(1, 4);

        // Verify original insertion order
        ArrayList<Anime> originalOrder = watchlist.organizeWatchList(3, 4);

        assertEquals(4, originalOrder.size());

        assertEquals("Naruto", originalOrder.get(0).getTitle());
        assertEquals("Bleach", originalOrder.get(1).getTitle());
        assertEquals("AOT", originalOrder.get(2).getTitle());
        assertEquals("Death Note", originalOrder.get(3).getTitle());

        // Perform newest-first sorting
        watchlist.organizeWatchList(2, 4);

        // Verify original insertion order again
        originalOrder = watchlist.organizeWatchList(3, 4);

        assertEquals(4, originalOrder.size());

        assertEquals("Naruto", originalOrder.get(0).getTitle());
        assertEquals("Bleach", originalOrder.get(1).getTitle());
        assertEquals("AOT", originalOrder.get(2).getTitle());
        assertEquals("Death Note", originalOrder.get(3).getTitle());

        assertEquals(4, watchlist.size());

    }

    @Test
    void testFilterCompleted() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "PLAN TO WATCH");
        watchlist.addAnime("One Piece", "WATCHING");
        watchlist.addAnime("Monster", "PLAN TO WATCH");

        ArrayList<Anime> result = watchlist.organizeWatchList(3, 1);

        assertEquals(2, result.size());

        assertEquals("Naruto", result.get(0).getTitle());
        assertEquals("AOT", result.get(1).getTitle());

        assertEquals("COMPLETED", result.get(0).getWatchStatus());
        assertEquals("COMPLETED", result.get(1).getWatchStatus());
    }

    @Test
    void testFilterWatching() throws IOException{
        
        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "PLAN TO WATCH");
        watchlist.addAnime("One Piece", "WATCHING");
        watchlist.addAnime("Monster", "PLAN TO WATCH");

        ArrayList<Anime> result = watchlist.organizeWatchList(3, 2);

        assertEquals(2, result.size());

        assertEquals("Bleach", result.get(0).getTitle());
        assertEquals("One Piece", result.get(1).getTitle());

        assertEquals("WATCHING", result.get(0).getWatchStatus());
        assertEquals("WATCHING", result.get(1).getWatchStatus());
    }

    @Test
    void testFilterPlanToWatch() throws IOException{
        
        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "PLAN TO WATCH");
        watchlist.addAnime("One Piece", "WATCHING");
        watchlist.addAnime("Monster", "PLAN TO WATCH");

        ArrayList<Anime> result = watchlist.organizeWatchList(3, 3);

        assertEquals(2, result.size());

        assertEquals("Death Note", result.get(0).getTitle());
        assertEquals("Monster", result.get(1).getTitle());

        assertEquals("PLAN TO WATCH", result.get(0).getWatchStatus());
        assertEquals("PLAN TO WATCH", result.get(1).getWatchStatus());
    }

    @Test
    void testFilterAll() throws IOException{
            
        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "PLAN TO WATCH");
        watchlist.addAnime("One Piece", "WATCHING");
        watchlist.addAnime("Monster", "PLAN TO WATCH");

        // Filters to "PLAN TO WATCH"
        ArrayList<Anime> result = watchlist.organizeWatchList(3, 3);

        assertEquals(2, result.size());

        // Filters back to All statuses
        result = watchlist.organizeWatchList(3,4);

        assertEquals(6, result.size());

        assertEquals("Naruto", result.get(0).getTitle());
        assertEquals("Bleach", result.get(1).getTitle());
        assertEquals("AOT", result.get(2).getTitle());
        assertEquals("Death Note", result.get(3).getTitle());
        assertEquals("One Piece", result.get(4).getTitle());
        assertEquals("Monster", result.get(5).getTitle());

        assertEquals("COMPLETED", result.get(0).getWatchStatus());
        assertEquals("WATCHING", result.get(1).getWatchStatus());
        assertEquals("COMPLETED", result.get(2).getWatchStatus());
        assertEquals("PLAN TO WATCH", result.get(3).getWatchStatus());
        assertEquals("WATCHING", result.get(4).getWatchStatus());
        assertEquals("PLAN TO WATCH", result.get(5).getWatchStatus());

    }

    @Test
    void testFilterNoMatchingAnime() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "COMPLETED");

        ArrayList<Anime> result = watchlist.organizeWatchList(3, 3);

        assertNotNull(result);
        assertTrue(result.isEmpty());

        assertEquals(3, watchlist.size());
    }

    @Test
    void testFilteringDoesNotModifyOriginalWatchList() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "PLAN TO WATCH");
        watchlist.addAnime("One Piece", "WATCHING");
        watchlist.addAnime("Monster", "PLAN TO WATCH");

        // Apply each filter
        watchlist.organizeWatchList(3, 1);
        watchlist.organizeWatchList(3, 2);
        watchlist.organizeWatchList(3, 3);

        // Retrieve original watchlist order
        ArrayList<Anime> originalOrder = watchlist.organizeWatchList(3, 4);

        assertEquals(6, watchlist.size());
        assertEquals(6, originalOrder.size());

        assertEquals("Naruto", originalOrder.get(0).getTitle());
        assertEquals("Bleach", originalOrder.get(1).getTitle());
        assertEquals("AOT", originalOrder.get(2).getTitle());
        assertEquals("Death Note", originalOrder.get(3).getTitle());
        assertEquals("One Piece", originalOrder.get(4).getTitle());
        assertEquals("Monster", originalOrder.get(5).getTitle());
    }

    @Test
    void testCombinedSortingAndFiltering() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "PLAN TO WATCH");
        watchlist.addAnime("Monster", "COMPLETED");
        watchlist.addAnime("One Piece", "WATCHING");

        // Alphabetical and COMPLETED
        ArrayList<Anime> result = watchlist.organizeWatchList(1, 1);

        assertEquals(3, result.size());

        assertEquals("AOT", result.get(0).getTitle());
        assertEquals("Monster", result.get(1).getTitle());
        assertEquals("Naruto", result.get(2).getTitle());

        // Newest first and COMPLETED
        result = watchlist.organizeWatchList(2, 1);

        assertEquals(3, result.size());

        assertEquals("Monster", result.get(0).getTitle());
        assertEquals("AOT", result.get(1).getTitle());
        assertEquals("Naruto", result.get(2).getTitle());

        // Oldest first and COMPLETED
        result = watchlist.organizeWatchList(3, 1);

        assertEquals(3, result.size());

        assertEquals("Naruto", result.get(0).getTitle());
        assertEquals("AOT", result.get(1).getTitle());
        assertEquals("Monster", result.get(2).getTitle());

        assertEquals(6, watchlist.size());
    }

    @Test
    void testFilteringAfterStatusChange() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "PLAN TO WATCH");

        // Verify initial filtered results
        ArrayList<Anime> completedList = watchlist.organizeWatchList(3, 1);
        ArrayList<Anime> watchingList = watchlist.organizeWatchList(3, 2);

        assertEquals(2, completedList.size());
        assertEquals(1, watchingList.size());

        // Change Bleach's watch status
        watchlist.editStatus("Bleach", "COMPLETED");

        // Retrieve updated filtered results
        completedList = watchlist.organizeWatchList(3, 1);
        watchingList = watchlist.organizeWatchList(3, 2);

        assertEquals(3, completedList.size());
        assertTrue(watchingList.isEmpty());

        assertEquals("Naruto", completedList.get(0).getTitle());
        assertEquals("Bleach", completedList.get(1).getTitle());
        assertEquals("AOT", completedList.get(2).getTitle());

        assertEquals("COMPLETED", completedList.get(1).getWatchStatus());

        assertEquals(4, watchlist.size());
    }

    @Test
    void testRankByRating() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "COMPLETED");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "COMPLETED");

        watchlist.editRating("Naruto", 8.5);
        watchlist.editRating("Bleach", 7.5);
        watchlist.editRating("AOT", 9.5);
        watchlist.editRating("Death Note", 9.0);

        ArrayList<Anime> rankings = watchlist.rankByRating();

        assertEquals(4, rankings.size());

        assertEquals("AOT", rankings.get(0).getTitle());
        assertEquals("Death Note", rankings.get(1).getTitle());
        assertEquals("Naruto", rankings.get(2).getTitle());
        assertEquals("Bleach", rankings.get(3).getTitle());

        assertEquals(9.5, rankings.get(0).getRating());
        assertEquals(9.0, rankings.get(1).getRating());
        assertEquals(8.5, rankings.get(2).getRating());
        assertEquals(7.5, rankings.get(3).getRating());
    }

    @Test
    void testRankingWithEqualRatings() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "COMPLETED");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "COMPLETED");

        watchlist.editRating("Naruto", 8.5);
        watchlist.editRating("Bleach", 9.0);
        watchlist.editRating("AOT", 9.0);
        watchlist.editRating("Death Note", 7.5);

        ArrayList<Anime> rankings = watchlist.rankByRating();

        assertEquals(4, rankings.size());

        assertEquals("Bleach", rankings.get(0).getTitle());
        assertEquals("AOT", rankings.get(1).getTitle());
        assertEquals("Naruto", rankings.get(2).getTitle());
        assertEquals("Death Note", rankings.get(3).getTitle());

        assertEquals(9.0, rankings.get(0).getRating());
        assertEquals(9.0, rankings.get(1).getRating());
        assertEquals(8.5, rankings.get(2).getRating());
        assertEquals(7.5, rankings.get(3).getRating());
    }

    @Test
    void testRankingWithUnratedAnime() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "PLAN TO WATCH");
        watchlist.addAnime("Monster", "COMPLETED");

        watchlist.editRating("Naruto", 8.5);
        watchlist.editRating("AOT", 9.5);
        watchlist.editRating("Monster", 0.0);

        ArrayList<Anime> rankings = watchlist.rankByRating();

        assertEquals(5, rankings.size());

        assertEquals("AOT", rankings.get(0).getTitle());
        assertEquals("Naruto", rankings.get(1).getTitle());
        assertEquals("Monster", rankings.get(2).getTitle());
        assertEquals("Bleach", rankings.get(3).getTitle());
        assertEquals("Death Note", rankings.get(4).getTitle());

        assertEquals(9.5, rankings.get(0).getRating());
        assertEquals(8.5, rankings.get(1).getRating());
        assertEquals(0.0, rankings.get(2).getRating());
        assertEquals(-1.0, rankings.get(3).getRating());
        assertEquals(-1.0, rankings.get(4).getRating());
    }

    @Test
    void testRankingEmptyWatchList(){

        ArrayList<Anime> rankings = watchlist.rankByRating();

        assertNotNull(rankings);
        assertTrue(rankings.isEmpty());

        assertEquals(0, watchlist.size());
    }

    @Test
    void testRankingDoesNotModifyOriginalWatchList() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "COMPLETED");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "COMPLETED");

        watchlist.editRating("Naruto", 8.5);
        watchlist.editRating("Bleach", 7.5);
        watchlist.editRating("AOT", 9.5);
        watchlist.editRating("Death Note", 9.0);

        // Perform ranking
        watchlist.rankByRating();

        // Retrieve original insertion order
        ArrayList<Anime> originalOrder = watchlist.organizeWatchList(3, 4);

        assertEquals(4, watchlist.size());
        assertEquals(4, originalOrder.size());

        assertEquals("Naruto", originalOrder.get(0).getTitle());
        assertEquals("Bleach", originalOrder.get(1).getTitle());
        assertEquals("AOT", originalOrder.get(2).getTitle());
        assertEquals("Death Note", originalOrder.get(3).getTitle());

        assertEquals(8.5, originalOrder.get(0).getRating());
        assertEquals(7.5, originalOrder.get(1).getRating());
        assertEquals(9.5, originalOrder.get(2).getRating());
        assertEquals(9.0, originalOrder.get(3).getRating());
    }

    @Test
    void testRankingAfterRatingChange() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "COMPLETED");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "COMPLETED");

        watchlist.editRating("Naruto", 8.5);
        watchlist.editRating("Bleach", 7.5);
        watchlist.editRating("AOT", 9.5);
        watchlist.editRating("Death Note", 9.0);

        // Verify initial rankings
        ArrayList<Anime> rankings = watchlist.rankByRating();

        assertEquals(4, rankings.size());

        assertEquals("AOT", rankings.get(0).getTitle());
        assertEquals("Death Note", rankings.get(1).getTitle());
        assertEquals("Naruto", rankings.get(2).getTitle());
        assertEquals("Bleach", rankings.get(3).getTitle());

        // Change the lowest-ranked anime's rating
        watchlist.editRating("Bleach", 10.0);

        // Retrieve updated rankings
        rankings = watchlist.rankByRating();

        assertEquals(4, rankings.size());

        assertEquals("Bleach", rankings.get(0).getTitle());
        assertEquals("AOT", rankings.get(1).getTitle());
        assertEquals("Death Note", rankings.get(2).getTitle());
        assertEquals("Naruto", rankings.get(3).getTitle());

        assertEquals(10.0, rankings.get(0).getRating());
        assertEquals(9.5, rankings.get(1).getRating());
        assertEquals(9.0, rankings.get(2).getRating());
        assertEquals(8.5, rankings.get(3).getRating());

        assertEquals(4, watchlist.size());
    }

    @Test
    void testAddedAnimePersists() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");

        // Create a separate WatchList using the same file
        WatchList reloadedWatchlist = new WatchList(testFile);

        assertEquals(2, reloadedWatchlist.size());

        Anime result1 = reloadedWatchlist.findAnime("Naruto");
        Anime result2 = reloadedWatchlist.findAnime("Bleach");

        assertNotNull(result1);
        assertNotNull(result2);

        assertEquals("Naruto", result1.getTitle());
        assertEquals("COMPLETED", result1.getWatchStatus());
        assertEquals(-1.0, result1.getRating());
        assertEquals("N/A", result1.getDescription());

        assertEquals("Bleach", result2.getTitle());
        assertEquals("WATCHING", result2.getWatchStatus());
        assertEquals(-1.0, result2.getRating());
        assertEquals("N/A", result2.getDescription());
    }

    @Test
    void testRemovedAnimePersists() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "PLAN TO WATCH");

        watchlist.remAnime("Bleach");

        WatchList reloadedWatchlist = new WatchList(testFile);

        assertEquals(2, reloadedWatchlist.size());

        assertTrue(reloadedWatchlist.containsAnime("Naruto"));
        assertTrue(reloadedWatchlist.containsAnime("AOT"));
        assertFalse(reloadedWatchlist.containsAnime("Bleach"));
    }

    @Test
    void testEditedStatusPersists() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "PLAN TO WATCH");

        watchlist.editStatus("Bleach", "COMPLETED");

        WatchList reloadedWatchlist = new WatchList(testFile);

        assertEquals(3, reloadedWatchlist.size());

        Anime result1 = reloadedWatchlist.findAnime("Naruto");
        Anime result2 = reloadedWatchlist.findAnime("Bleach");
        Anime result3 = reloadedWatchlist.findAnime("AOT");

        assertNotNull(result1);
        assertNotNull(result2);
        assertNotNull(result3);

        assertEquals("COMPLETED", result1.getWatchStatus());
        assertEquals("COMPLETED", result2.getWatchStatus());
        assertEquals("PLAN TO WATCH", result3.getWatchStatus());
    }

    @Test
    void testEditedRatingPersists() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "COMPLETED");

        watchlist.editRating("Naruto", 8.5);
        watchlist.editRating("Bleach", 7.5);
        watchlist.editRating("AOT", 9.5);

        // Update an existing rating
        watchlist.editRating("Bleach", 9.0);

        WatchList reloadedWatchlist = new WatchList(testFile);

        assertEquals(3, reloadedWatchlist.size());

        Anime result1 = reloadedWatchlist.findAnime("Naruto");
        Anime result2 = reloadedWatchlist.findAnime("Bleach");
        Anime result3 = reloadedWatchlist.findAnime("AOT");

        assertNotNull(result1);
        assertNotNull(result2);
        assertNotNull(result3);

        assertEquals(8.5, result1.getRating());
        assertEquals(9.0, result2.getRating());
        assertEquals(9.5, result3.getRating());
    }

    @Test
    void testEditedDescriptionPersists() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "COMPLETED");

        watchlist.editDesc("Naruto", "Great Characters");
        watchlist.editDesc("Bleach", "Good Fights");

        // Update an existing description
        watchlist.editDesc("Bleach", "Excellent Fight Scenes");

        WatchList reloadedWatchlist = new WatchList(testFile);

        assertEquals(3, reloadedWatchlist.size());

        Anime result1 = reloadedWatchlist.findAnime("Naruto");
        Anime result2 = reloadedWatchlist.findAnime("Bleach");
        Anime result3 = reloadedWatchlist.findAnime("AOT");

        assertNotNull(result1);
        assertNotNull(result2);
        assertNotNull(result3);

        assertEquals("Great Characters", result1.getDescription());
        assertEquals("Excellent Fight Scenes", result2.getDescription());
        assertEquals("N/A", result3.getDescription());
    }

    @Test
    void testInsertionOrderPersists() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "COMPLETED");
        watchlist.addAnime("Death Note", "PLAN TO WATCH");

        watchlist.editRating("Naruto", 8.5);
        watchlist.editRating("AOT", 9.5);

        // Perform sorting, filtering, and ranking
        watchlist.organizeWatchList(1, 4);
        watchlist.organizeWatchList(2, 4);
        watchlist.organizeWatchList(3, 1);
        watchlist.rankByRating();

        // Trigger another save after organizing the watchlist
        watchlist.editDesc("Naruto", "Great Characters");

        WatchList reloadedWatchlist = new WatchList(testFile);

        ArrayList<Anime> originalOrder =
            reloadedWatchlist.organizeWatchList(3, 4);

        assertEquals(4, reloadedWatchlist.size());
        assertEquals(4, originalOrder.size());

        assertEquals("Naruto", originalOrder.get(0).getTitle());
        assertEquals("Bleach", originalOrder.get(1).getTitle());
        assertEquals("AOT", originalOrder.get(2).getTitle());
        assertEquals("Death Note", originalOrder.get(3).getTitle());
    }

    @Test
    void testEmptyWatchListPersists() throws IOException{

        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "PLAN TO WATCH");

        watchlist.remAnime("Naruto");
        watchlist.remAnime("Bleach");
        watchlist.remAnime("AOT");

        assertTrue(watchlist.isEmpty());

        WatchList reloadedWatchlist = new WatchList(testFile);

        assertTrue(reloadedWatchlist.isEmpty());
        assertEquals(0, reloadedWatchlist.size());

        assertFalse(reloadedWatchlist.containsAnime("Naruto"));
        assertFalse(reloadedWatchlist.containsAnime("Bleach"));
        assertFalse(reloadedWatchlist.containsAnime("AOT"));
    }

    @Test
    void testMultipleOperationsPersist() throws IOException{

        // Add anime
        watchlist.addAnime("Naruto", "COMPLETED");
        watchlist.addAnime("Bleach", "WATCHING");
        watchlist.addAnime("AOT", "PLAN TO WATCH");
        watchlist.addAnime("Death Note", "COMPLETED");

        // Edit Naruto
        watchlist.editRating("Naruto", 8.5);
        watchlist.editDesc("Naruto", "Great Characters");

        // Edit AOT
        watchlist.editStatus("AOT", "COMPLETED");
        watchlist.editRating("AOT", 9.5);
        watchlist.editDesc("AOT", "Excellent Story");

        // Remove Bleach
        watchlist.remAnime("Bleach");

        // Add another anime
        watchlist.addAnime("Monster", "PLAN TO WATCH");

        // Reload saved data
        WatchList reloadedWatchlist = new WatchList(testFile);

        assertEquals(4, reloadedWatchlist.size());
        assertFalse(reloadedWatchlist.containsAnime("Bleach"));

        Anime result1 = reloadedWatchlist.findAnime("Naruto");
        Anime result2 = reloadedWatchlist.findAnime("AOT");
        Anime result3 = reloadedWatchlist.findAnime("Death Note");
        Anime result4 = reloadedWatchlist.findAnime("Monster");

        assertNotNull(result1);
        assertNotNull(result2);
        assertNotNull(result3);
        assertNotNull(result4);

        // Verify Naruto
        assertEquals("Naruto", result1.getTitle());
        assertEquals("COMPLETED", result1.getWatchStatus());
        assertEquals(8.5, result1.getRating());
        assertEquals("Great Characters", result1.getDescription());

        // Verify AOT
        assertEquals("AOT", result2.getTitle());
        assertEquals("COMPLETED", result2.getWatchStatus());
        assertEquals(9.5, result2.getRating());
        assertEquals("Excellent Story", result2.getDescription());

        // Verify Death Note
        assertEquals("Death Note", result3.getTitle());
        assertEquals("COMPLETED", result3.getWatchStatus());
        assertEquals(-1.0, result3.getRating());
        assertEquals("N/A", result3.getDescription());

        // Verify Monster
        assertEquals("Monster", result4.getTitle());
        assertEquals("PLAN TO WATCH", result4.getWatchStatus());
        assertEquals(-1.0, result4.getRating());
        assertEquals("N/A", result4.getDescription());

        // Verify preserved insertion order
        ArrayList<Anime> originalOrder =
            reloadedWatchlist.organizeWatchList(3, 4);

        assertEquals(4, originalOrder.size());

        assertEquals("Naruto", originalOrder.get(0).getTitle());
        assertEquals("AOT", originalOrder.get(1).getTitle());
        assertEquals("Death Note", originalOrder.get(2).getTitle());
        assertEquals("Monster", originalOrder.get(3).getTitle());
    }
}
