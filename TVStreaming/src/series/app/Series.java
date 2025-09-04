package series.app;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
// (Farrell, 2022), (OpenAI, 2023)

public class Series {
    
    Scanner scanner = new Scanner(System.in);
    
    // Array
    SeriesModel[] seriesArray = new SeriesModel[30];
    int seriesCount = 0;

    // Method to capture a new series  
    public void CaptureSeries(){  
        if (seriesCount >= seriesArray.length){
            System.out.println("The maximum series limit has been reached. Youare unable to add more series");
            return;
        }
      
        System.out.println("Please enter the series' ID");
        String id = scanner.nextLine();
      
        System.out.println("Please enter the series' name");
        String name = scanner.nextLine();
        
        // Validate age
        String age;
        
        while (true) {
            System.out.println("Please enter the series' age restriction");
          
            try {
                age = scanner.nextLine();
                int ageCheck = Integer.parseInt(age);
                if (ageCheck > 1 && ageCheck < 19) {
                    break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid age.");
            }
        }
        
        // Validate number of episodes entered
        String episodes;
        
        while (true) {
            System.out.println("Please enter the number of episodes in the series");
          
            try {
                episodes = scanner.nextLine();
                int episodesCheck = Integer.parseInt(episodes);
                if (episodesCheck >= 0) {
                    break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number of episodes.");
            }
        }
      
        //Creating a newseries and storing into an array
        SeriesModel newSeries = new SeriesModel (id, name, age, episodes);
        seriesArray[seriesCount] = newSeries;
        seriesCount++;
      
        System.out.println("The series has been successfully captured.");
    }

    // Method to search for a series            
    public void SearchSeries(){         
        System.out.println("Please enter the ID of the series to search.");
        String searchId = scanner.nextLine(); 
        boolean found = false;
    
        for (int i = 0; i < seriesCount; i++){
            if (seriesArray[i].getSeriesId().equalsIgnoreCase(searchId)){
                System.out.println("Series found");
                System.out.println("ID: " + seriesArray[i].getSeriesId());
                System.out.println("Name: " + seriesArray[i].getSeriesName());
                System.out.println("Age restriction: " + seriesArray[i].getSeriesAge());
                System.out.println("Episodes: " + seriesArray[i].getSeriesNumberOfEpisodes());
                found = true;
                break;
            }
        }
    
        if (found == false) {
            System.out.println("The series was not found.");
        }
    }
    
    // Method to update a series  
    public void UpdateSeries(){ 
        System.out.println("Please enter the series ID to update: ");
        String updateId = scanner.nextLine();
        boolean found = false;
        
        for (int i = 0; i < seriesCount; i++){
            if (seriesArray[i].getSeriesId().equalsIgnoreCase(updateId)){
                System.out.println("Please enter the new age restriction:");
                String newAge = scanner.nextLine();
                seriesArray[i].setSeriesAge(newAge);
                System.out.println("The series age restriction has been successfully updated");
                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("The series was not found.");
        }
    }

    // Method to delete a series 
    public void DeleteSeries() {
        System.out.println("Please enter the series ID belonging to the series you would like to delete:");
        String deleteId = scanner.nextLine();
        boolean found = false;
        
        for (int i = 0; i < seriesCount; i++) {
            if (seriesArray[i].getSeriesId().equalsIgnoreCase(deleteId)) {
                for (int j = i; j < seriesCount - 1; j++) {
                    seriesArray[j] = seriesArray[j + 1];
                }
                seriesArray[seriesCount - 1] = null;
                seriesCount--;
                System.out.println("The series was successfully deleted.");
                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("The series was not found.");
        }
    }

            
    // Method to create a series report
    public void SeriesReport(){         
        if (seriesCount == 0){
            System.out.println("There are no series to display at present.");
            return;
        }

        System.out.println("Series Report:");
        for (int i = 0; i < seriesCount; i++){
            System.out.println("-------------------------------------------------" +
                "\n Series ID: " + seriesArray[i].getSeriesId() +
                "\n Series Name: " + seriesArray[i].getSeriesName() +
                "\n Series Age Restriction: " + seriesArray[i].getSeriesAge() +
                "\n Number of episodes: " + seriesArray[i].getSeriesNumberOfEpisodes() +
                "\n -------------------------------------------------");
        }
    }
   
    // Method to exit the application            
    public void ExitSeriesApplication(){         
        System.out.println("Thank you for using the Series Application. Goodbye!");
    }

}

/* Reference List
1. Farrell, J. (2022). Java Programming. 10th ed. S.L.: Cengage Learning.
2. OpenAI, 2023. ChatGPT
3. W3schools.com (no date) W3Schools Online Web Tutorials. Available at: https://www.w3schools.com/java/java_arraylist.asp (Accessed: 04 September 2025).
4. (No date) YouTube. Available at: https://youtu.be/9sedqE2xDZI?si=p8q-t2_-sS5tFJtY (Accessed: 04 September 2025). 
5. Java tutorial for Beginners (2025) ☕ (no date) YouTube. Available at: https://youtube.com/playlist?list=PLZPZq0r_RZOOj_NOZYq_R2PECIMglLemc&si=rBjvrILF1gJSLNTH (Accessed: 04 September 2025).
*/
