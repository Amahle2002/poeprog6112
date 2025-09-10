import org.junit.jupiter.api.*;
import java.io.*;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class SeriesTest {
    private Series series;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        series = new Series(new Scanner(System.in));
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(System.out);
    }

    // ✅ Search Series (found)
    @Test
    void testSearchSeries_Found() {
        SeriesModel model = new SeriesModel("S001", "Breaking Bad", 18, 10);
        series.addSeries(model);

        String input = "S001\n";
        series = new Series(new Scanner(new ByteArrayInputStream(input.getBytes())));
        series.addSeries(model);
        series.searchSeries();

        assertTrue(outputStream.toString().contains("Series found"));
        assertTrue(outputStream.toString().contains("Breaking Bad"));
    }

    // ❌ Search Series (not found)
    @Test
    void testSearchSeries_NotFound() {
        String input = "999\n";
        series = new Series(new Scanner(new ByteArrayInputStream(input.getBytes())));
        series.searchSeries();

        assertTrue(outputStream.toString().contains("❌ No series found"));
    }

    // 🔄 Update Series
    @Test
    void testUpdateSeries() {
        SeriesModel model = new SeriesModel("S002", "Friends", 13, 236);
        series.addSeries(model);

        String input = "S002\nNew Friends\n15\n250\n";
        series = new Series(new Scanner(new ByteArrayInputStream(input.getBytes())));
        series.addSeries(model);
        series.updateSeries();

        assertTrue(outputStream.toString().contains("✅ Series updated successfully!"));
        assertEquals("New Friends", model.seriesName);
        assertEquals(15, model.seriesAge);
        assertEquals(250, model.seriesNumberOfEpisodes);
    }

    // 🗑 Delete Series (found)
    @Test
    void testDeleteSeries_Found() {
        SeriesModel model = new SeriesModel("S003", "Game of Thrones", 18, 73);
        series.addSeries(model);

        String input = "S003\nY\n";
        series = new Series(new Scanner(new ByteArrayInputStream(input.getBytes())));
        series.addSeries(model);
        series.deleteSeries();

        assertTrue(outputStream.toString().contains("✅ Series deleted successfully!"));
        assertTrue(series.getSeriesList().isEmpty());
    }

    // 🗑 Delete Series (not found)
    @Test
    void testDeleteSeries_NotFound() {
        String input = "S404\n";
        series = new Series(new Scanner(new ByteArrayInputStream(input.getBytes())));
        series.deleteSeries();

        assertTrue(outputStream.toString().contains("❌ No series found"));
    }

    // 👶 Age restriction (valid age)
    @Test
    void testSeriesAgeRestriction_Valid() {
        String input = "S005\nCartoon\n10\n20\nN\n";
        series = new Series(new Scanner(new ByteArrayInputStream(input.getBytes())));
        series.captureSeries();

        assertTrue(outputStream.toString().contains("✅ Series 'Cartoon' added successfully!"));
        assertEquals(10, series.getSeriesList().get(0).seriesAge);
    }

    // 👶 Age restriction (invalid age, then valid retry)
    @Test
    void testSeriesAgeRestriction_Invalid() {
        // 0 = invalid → triggers error → then retry with 10 → valid
        String input = "S006\nCartoon\n0\n10\n20\nN\n";
        series = new Series(new Scanner(new ByteArrayInputStream(input.getBytes())));
        series.captureSeries();

        String output = outputStream.toString();
        assertTrue(output.contains("❌ Age must be greater than 0."));
        assertTrue(output.contains("✅ Series 'Cartoon' added successfully!"));
        assertEquals(10, series.getSeriesList().get(0).seriesAge);
    }
}
