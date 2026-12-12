import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AnimeTest{

    @Test
    void testDefaultConstructorValues(){

        Anime anime = new Anime("Naruto", "COMPLETED");

        assertEquals("Naruto", anime.getTitle());
        assertEquals("COMPLETED", anime.getWatchStatus());
        assertEquals(-1.0, anime.getRating());
        assertEquals("N/A", anime.getDescription());
    }

    @Test
    void testParameterizedConstructor(){

        Anime anime = new Anime("Naruto", "COMPLETED", 7.5, "Classic Shonen");

        assertEquals("Naruto", anime.getTitle());
        assertEquals("COMPLETED", anime.getWatchStatus());
        assertEquals(7.5, anime.getRating());
        assertEquals("Classic Shonen", anime.getDescription());
    }

    @Test
    void testSetWatchStatus(){
        
        Anime anime = new Anime("Naruto", "WATCHING", 7.5, "Classic Shonen");

        assertEquals("Naruto", anime.getTitle());
        assertEquals("WATCHING", anime.getWatchStatus());
        assertEquals(7.5, anime.getRating());
        assertEquals("Classic Shonen", anime.getDescription());

        anime.setWatchStatus("COMPLETED");

        assertEquals("Naruto", anime.getTitle());
        assertEquals("COMPLETED", anime.getWatchStatus());
        assertEquals(7.5, anime.getRating());
        assertEquals("Classic Shonen", anime.getDescription());
    }

    @Test
    void testSetRating(){

        Anime anime = new Anime("Naruto", "WATCHING", 0, "Classic Shonen");

        assertEquals("Naruto", anime.getTitle());
        assertEquals("WATCHING", anime.getWatchStatus());
        assertEquals(0, anime.getRating());
        assertEquals("Classic Shonen", anime.getDescription());

        anime.setRating(7.5);

        assertEquals("Naruto", anime.getTitle());
        assertEquals("WATCHING", anime.getWatchStatus());
        assertEquals(7.5, anime.getRating());
        assertEquals("Classic Shonen", anime.getDescription());
    }

    @Test
    void testSetDescription(){

        Anime anime = new Anime("Naruto", "WATCHING", 7.5, "N/A");

        assertEquals("Naruto", anime.getTitle());
        assertEquals("WATCHING", anime.getWatchStatus());
        assertEquals(7.5, anime.getRating());
        assertEquals("N/A", anime.getDescription());

        anime.setDescription("Classic Shonen");

        assertEquals("Naruto", anime.getTitle());
        assertEquals("WATCHING", anime.getWatchStatus());
        assertEquals(7.5, anime.getRating());
        assertEquals("Classic Shonen", anime.getDescription());
    }

    @Test
    void testSeperateAnimeIndependence(){
        
        Anime anime1 = new Anime("Naruto", "COMPLETED", 7.5, "Classic Shonen");
        Anime anime2 = new Anime("Bleach", "PLAN TO WATCH", 0, "N/A");

        anime2.setWatchStatus("WATCHING");
        anime2.setRating(6);
        anime2.setDescription("Cool Vibe");

        assertEquals("Bleach", anime2.getTitle());
        assertEquals("WATCHING", anime2.getWatchStatus());
        assertEquals(6, anime2.getRating());
        assertEquals("Cool Vibe", anime2.getDescription());

        assertEquals("Naruto", anime1.getTitle());
        assertEquals("COMPLETED", anime1.getWatchStatus());
        assertEquals(7.5, anime1.getRating());
        assertEquals("Classic Shonen", anime1.getDescription());
    }
    
}
