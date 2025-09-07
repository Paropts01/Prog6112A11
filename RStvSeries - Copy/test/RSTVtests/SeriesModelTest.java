package RSTVtests;

import rstvseries.SeriesModel;
import rstvseries.Series;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SeriesModelTest {

    @BeforeEach
    void setUp() {
        // Clear seriesList before each test
        SeriesModel.clearAll();

        // Add sample data
        SeriesModel.addSeries(new Series(1, "Breaking Bad", 18, 62));
        SeriesModel.addSeries(new Series(2, "Stranger Things", 13, 34));
    }

    // testSearchSeries
    @Test
    void testSearchSeries() {
        Series s = SeriesModel.searchSeries(1);
        assertNotNull(s);
        assertEquals("Breaking Bad", s.getSeriesName());
    }

    // testSearchSeries_SeriesNotFound
    @Test
    void testSearchSeries_SeriesNotFound() {
        Series s = SeriesModel.searchSeries(999);
        assertNull(s);
    }

    // testUpdateSeries
    @Test
    void testUpdateSeries(int newEpisodes) {
        boolean updated = SeriesModel.updateSeries(2, "Stranger Things Updated", 15, newEpisodes);
        assertTrue(updated);

        Series s = SeriesModel.searchSeries(2);
        assertEquals("Stranger Things Updated", s.getSeriesName());
        assertEquals(15, s.getSeriesAgeRestriction());
        assertEquals(35, s.getNumOfEpisodes());
    }

    // testDeleteSeries
    @Test
    void testDeleteSeries() {
        boolean deleted = SeriesModel.deleteSeries(1);
        assertTrue(deleted);
        assertNull(SeriesModel.searchSeries(1));
    }

    // testDeleteSeries_SeriesNotFound
    @Test
    void testDeleteSeries_SeriesNotFound() {
        boolean deleted = SeriesModel.deleteSeries(999);
        assertFalse(deleted);
    }

    // testAgeRestriction_AgeValid
    @Test
    void testAgeRestriction_AgeValid() {
        assertTrue(SeriesModel.isAgeValid(18));
        assertTrue(SeriesModel.isAgeValid(2));
        assertTrue(SeriesModel.isAgeValid(21));
    }

    // testAgeRestriction_AgeInvalid
    @Test
    void testAgeRestriction_AgeInvalid() {
        assertFalse(SeriesModel.isAgeValid(-1));
        assertFalse(SeriesModel.isAgeValid(30));
    }
}