/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ajexpackingsystem;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author SC-2024
 */
public class AjexPackingSystemTest {
    
    public AjexPackingSystemTest() {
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
     * Test of submitPackagingRequest method, of class AjexPackingSystem.
     */
    
    // Test valid request
    @Test
    public void testValidRequest() {

        AjexPackingSystem instance = new AjexPackingSystem();

        boolean expResult = true;
        boolean result = instance.submitPackagingRequest("Box", "Large", 10);

        assertEquals(expResult, result);
        assertEquals("Pending", instance.requests.get(0)[3]);

        System.out.println("Valid Request Test: Passed");
    }

    // Test invalid quantity
    @Test
    public void testInvalidQuantity() {

        AjexPackingSystem instance = new AjexPackingSystem();

        assertEquals(false, instance.submitPackagingRequest("Box", "Large", 0));

        assertEquals(false, instance.submitPackagingRequest("Box", "Large", -5));

        System.out.println("Invalid Quantity Test: Passed");
    }

    // Test invalid type and size
    @Test
    public void testInvalidTypeAndSize() {

        AjexPackingSystem instance = new AjexPackingSystem();

        assertEquals(false, instance.submitPackagingRequest("", "Large", 10));

        assertEquals(false, instance.submitPackagingRequest("Box", "", 10));

        assertEquals(false, instance.submitPackagingRequest(null, "Large", 10));

        assertEquals(false, instance.submitPackagingRequest("Box", null, 10));

        System.out.println("Invalid Type and Size Test: Passed");
    }
}