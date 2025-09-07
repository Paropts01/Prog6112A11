
package rstvseries;



public class Series
{ 
    private int SeriesID;
    private String SeriesName;
    private int SeriesAgeRestriction;
    private int NumOfEpisodes;

    // Constructor
    public Series(int SeriesID, String SeriesName, int SeriesAgeRestriction, int NumOfEpisodes) 
    {
        this.SeriesID = SeriesID;
        this.SeriesName = SeriesName;
        this.SeriesAgeRestriction = SeriesAgeRestriction;
        this.NumOfEpisodes = NumOfEpisodes;
        
       // seriesList.add(this);
    }

    // Getters
    public int getSeriesID()
    {
        return SeriesID;
    }

    public String getSeriesName()
    {
        return SeriesName;
    }

    public int SeriesAgeRestriction()
    {
        return SeriesAgeRestriction;
    }

    public int getNumOfEpisodes()
    {
        return NumOfEpisodes;
    }
    
    // --- Compatibility getters (match your older code) ---
    public int getID() { return SeriesID; }
    public String getName() { return SeriesName; }
    public int getSeriesAgeRestriction() { return SeriesAgeRestriction; }

    

    // Setters
    public void setSeriesName(String SeriesName) {
        this.SeriesName = SeriesName;
    }

    public void setSeriesAgeRestriction(int ageRestriction) {
        this.SeriesAgeRestriction = ageRestriction;
    }

    public void setNumOfEpisodes(int NumOfEpisodes) {
        this.NumOfEpisodes = NumOfEpisodes;
    }

    
    @Override
    public String toString() {
        return "SeriesID: " + SeriesID + 
               ", SeriesName: " + SeriesName + 
               ", Age Restriction: " + SeriesAgeRestriction + 
               ", Episodes: " + NumOfEpisodes;
    }


   
    
    
    
    
    
    
    
    
    
    
}



