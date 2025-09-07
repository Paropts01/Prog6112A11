
package rstvseries;

import java.util.ArrayList;

public class SeriesModel 
{

    private static ArrayList<Series> seriesList = new ArrayList<>();
    
    //capture
   public static void addSeries(Series s) {
        seriesList.add(s);
   }
      //search  
          public static Series searchSeries(int id) {
        for (Series s : seriesList) {
            if (s.getSeriesID() == id) {
                return s;
            }
        }
        return null;
    }


    // 3. Update
    public static boolean updateSeries(int SeriesID, String newSeriesName, int newAgeRestriction, int newEpisodes) {
        for (Series s : seriesList) {
            if (s.getSeriesID() == SeriesID) {
                s.setSeriesName(newSeriesName);
                s.setSeriesAgeRestriction(newAgeRestriction);
                s.setNumOfEpisodes(newEpisodes);
                return true;
            }
        }
        return false;
    }

    // 4. Delete
   public static boolean deleteSeries(int SeriesID) {
        for (Series s : seriesList) {
            if (s.getSeriesID() == SeriesID) {
                seriesList.remove(s);
                return true;
            }
        }
        return false;
    }
    
    public static boolean isAgeValid(int AgeRestriction) {
        return AgeRestriction >= 2 && AgeRestriction <= 18;
    }

    // 5. Get all (Series List)
    public static ArrayList<Series> getAllSeries() {
        return seriesList;
    }
    
     // Clears all stored series (useful for testing)
    public static void clearAll() {
        seriesList.clear();
    }
    


    // 6. Exit RStv
    public static void exitApp() {
        System.exit(0);
    }
    
   
    
}
