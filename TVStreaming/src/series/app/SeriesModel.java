package series.app;


import javax.swing.Action;
import javax.xml.namespace.QName;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lab_services_student
 */

// (Farrell, 2022), (OpenAI, 2023)

public class SeriesModel {
    
    //*****************this class holds the tv series data***********  

    // Declare variables
    public String SeriesId;
    public String SeriesName;
    public String SeriesAge;  
    public String SeriesNumberOfEpisodes;   

    // Constructor
    public SeriesModel (String id, String name, String age, String episodes) {   
        this.SeriesId = id;
        this.SeriesName = name;
        this.SeriesAge = age;
        this.SeriesNumberOfEpisodes = episodes;
    }
    
    //************Q: Are getters and setters necessary here

    // Getter and setter for series ID
    public String getSeriesId() {
        return SeriesId;
    }

    public void setSeriesId(String SeriesId) {
        this.SeriesId = SeriesId;
    }

    // Getter and setter for series name
    public String getSeriesName() {
        return SeriesName;
    }

    public void setSeriesName(String SeriesName) {
        this.SeriesName = SeriesName;
    }

    // Getter and setter for series age
    public String getSeriesAge() {
        return SeriesAge;
    }

    public void setSeriesAge(String SeriesAge) {
        this.SeriesAge = SeriesAge;
    }

// Getter and setter for number of epispdes     
    public String getSeriesNumberOfEpisodes() {
        return SeriesNumberOfEpisodes;
    }

    public void setSeriesNumberOfEpisodes(String SeriesNumberOfEpisodes) {
        this.SeriesNumberOfEpisodes = SeriesNumberOfEpisodes;
    }    
}

/* Reference List
1. Farrell, J. (2022). Java Programming. 10th ed. S.L.: Cengage Learning.
2. OpenAI, 2023. ChatGPT
3. W3schools.com (no date) W3Schools Online Web Tutorials. Available at: https://www.w3schools.com/java/java_arraylist.asp (Accessed: 04 September 2025).
4. (No date) YouTube. Available at: https://youtu.be/9sedqE2xDZI?si=p8q-t2_-sS5tFJtY (Accessed: 04 September 2025). 
5. Java tutorial for Beginners (2025) ☕ (no date) YouTube. Available at: https://youtube.com/playlist?list=PLZPZq0r_RZOOj_NOZYq_R2PECIMglLemc&si=rBjvrILF1gJSLNTH (Accessed: 04 September 2025).
*/