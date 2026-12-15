import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.io.PrintWriter;

public class DataManagerTest {

    @TempDir
    File tempDir;

    private File testFile;

    @BeforeEach
    void setUp(){
        testFile = new File(tempDir, "TestFile.txt");
    }


    @Test
    void testFileCreation() throws IOException{
        
        assertFalse(testFile.exists());

        new DataManager(testFile);

        assertTrue(testFile.isFile());

    }

    @Test
    void testDirectoryCreation() throws IOException{
        
        File testFile = new File(tempDir, "TestFolder/TestFile.txt");
        File folder = testFile.getAbsoluteFile().getParentFile();

        assertFalse(folder.exists());

        new DataManager(testFile);

        assertTrue(folder.isDirectory());
        assertTrue(testFile.isFile());

    }

    @Test
    void testLoadEmptyFile() throws IOException{
        
        DataManager manager = new DataManager(testFile);

        ArrayList<Anime> testList = manager.loadData();

        assertTrue(testList.isEmpty());

    }

    @Test
    void testSaveAndLoadDefaultData() throws IOException{
        
        DataManager manager = new DataManager(testFile);

        ArrayList<Anime> testList = manager.loadData();
        assertTrue(testList.isEmpty());

        Anime anime1 = new Anime("TestName1", "COMPLETED");
        Anime anime2 = new Anime("TestName2", "WATCHING");

        testList.add(anime1);
        testList.add(anime2);

        manager.saveData(testList);
        testList = manager.loadData();

        assertEquals(2, testList.size());

        assertEquals("TestName1", testList.get(0).getTitle());
        assertEquals("TestName2", testList.get(1).getTitle());
        
        assertEquals("COMPLETED", testList.get(0).getWatchStatus());
        assertEquals("WATCHING", testList.get(1).getWatchStatus());

        assertEquals(-1, testList.get(0).getRating());
        assertEquals(-1, testList.get(1).getRating());

        assertEquals("N/A", testList.get(0).getDescription());
        assertEquals("N/A", testList.get(1).getDescription());

    }

    @Test
    void testSaveAndLoadCustomizedData() throws IOException{

        DataManager manager = new DataManager(testFile);

        ArrayList<Anime> testList = manager.loadData();
        assertTrue(testList.isEmpty());

        Anime anime1 = new Anime("TestName1", "COMPLETED", 10, "Great Anime");
        Anime anime2 = new Anime("TestName2", "COMPLETED", 1.5, "Terrible Anime");

        testList.add(anime1);
        testList.add(anime2);

        manager.saveData(testList);
        testList = manager.loadData();

        assertEquals(2, testList.size());

        assertEquals("TestName1", testList.get(0).getTitle());
        assertEquals("TestName2", testList.get(1).getTitle());
        
        assertEquals("COMPLETED", testList.get(0).getWatchStatus());
        assertEquals("COMPLETED", testList.get(1).getWatchStatus());

        assertEquals(10, testList.get(0).getRating());
        assertEquals(1.5, testList.get(1).getRating());

        assertEquals("Great Anime", testList.get(0).getDescription());
        assertEquals("Terrible Anime", testList.get(1).getDescription());

    }


    @Test
    void testLoadTwoFieldFileData() throws IOException{
        
        try(PrintWriter writer = new PrintWriter(testFile)){
            writer.println("Naruto | COMPLETED");
            writer.println("Bleach | WATCHING");
        }

        DataManager manager = new DataManager(testFile);

        ArrayList<Anime> testList = manager.loadData();

        assertEquals(2, testList.size());

        assertEquals("Naruto", testList.get(0).getTitle());
        assertEquals("Bleach", testList.get(1).getTitle());
        
        assertEquals("COMPLETED", testList.get(0).getWatchStatus());
        assertEquals("WATCHING", testList.get(1).getWatchStatus());

        assertEquals(-1, testList.get(0).getRating());
        assertEquals(-1, testList.get(1).getRating());

        assertEquals("N/A", testList.get(0).getDescription());
        assertEquals("N/A", testList.get(1).getDescription());

    }

    @Test
    void testLoadMalformedData() throws IOException{
        setUp();
        
        try(PrintWriter writer = new PrintWriter(testFile)){
            writer.println("Naruto | COMPLETED");
            writer.println("InvalidAnime");
            writer.println("One Piece | WATCHING | 9.5");
            writer.println("Dragon Ball | COMPLETED | abc | Great Anime");
            writer.println("Bleach | WATCHING | 8.5 | Great Fights");
        }

        DataManager manager = new DataManager(testFile);

        ArrayList<Anime> testList = manager.loadData();

        assertEquals(2, testList.size());

        assertEquals("Naruto", testList.get(0).getTitle());
        assertEquals("Bleach", testList.get(1).getTitle());
        
        assertEquals("COMPLETED", testList.get(0).getWatchStatus());
        assertEquals("WATCHING", testList.get(1).getWatchStatus());

        assertEquals(-1, testList.get(0).getRating());
        assertEquals(8.5, testList.get(1).getRating());

        assertEquals("N/A", testList.get(0).getDescription());
        assertEquals("Great Fights", testList.get(1).getDescription());
    }

    
}
