public class SeriesModel {
    public String seriesId;
    public String seriesName;
    public int seriesAge;
    public int seriesNumberOfEpisodes;

    public SeriesModel(String seriesId, String seriesName, int seriesAge, int seriesNumberOfEpisodes) {
        this.seriesId = seriesId;
        this.seriesName = seriesName;
        this.seriesAge = seriesAge;
        this.seriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }

    public void displaySeriesInfo() {
        System.out.println("Series ID: " + seriesId);
        System.out.println("Series Name: " + seriesName);
        System.out.println("Age Restriction: " + seriesAge);
        System.out.println("Number of Episodes: " + seriesNumberOfEpisodes);
    }
}
