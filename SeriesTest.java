/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import series.app.Series;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author lab_services_student
 */
public class SeriesTest {
    
    public SeriesTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of UpdateSeries method, of class Series.
     */
    @Test
    public void testUpdateSeries() {
        System.out.println("UpdateSeries");
        Series instance = new Series();
        instance.UpdateSeries();
        fail("The series was not updated successfully.");
    }

    /**
     * Test of DeleteSeries method, of class Series.
     */
    @Test
    public void testDeleteSeries() {
        System.out.println("DeleteSeries");
        Series instance = new Series();
        instance.DeleteSeries();
        fail("The series was not deleted successfully.");
    }

    /**
     * Test of SeriesReport method, of class Series.
     */
    @Test
    public void testSeriesReport() {
        System.out.println("SeriesReport");
        Series instance = new Series();
        instance.SeriesReport();
        fail("The report was not created successfully.");
    }

    /**
     * Test of ExitSeriesApplication method, of class Series.
     */
    @Test
    public void testExitSeriesApplication() {
        System.out.println("ExitSeriesApplication");
        Series instance = new Series();
        instance.ExitSeriesApplication();
        fail("The application was not exited successfully.");
    }
    
}
