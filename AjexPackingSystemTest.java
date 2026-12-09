package ajexpackingsystem;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AjexPackingSystemTest {

    @Test
    public void testValidRequest() {
        AjexPackingSystem system = new AjexPackingSystem();

        boolean result = system.submitPackagingRequest("Box", "Large", 10);

        assertTrue(result);
        assertEquals("1", system.requests.get(0)[0]);
        assertEquals("Pending", system.requests.get(0)[4]);
    }

    @Test
    public void testInvalidQuantity() {
        AjexPackingSystem system = new AjexPackingSystem();

        assertFalse(system.submitPackagingRequest("Box", "Large", 0));
        assertFalse(system.submitPackagingRequest("Box", "Large", -5));
    }

    @Test
    public void testInvalidTypeAndSize() {
        AjexPackingSystem system = new AjexPackingSystem();

        assertFalse(system.submitPackagingRequest("", "Large", 10));
        assertFalse(system.submitPackagingRequest("Box", "", 10));
        assertFalse(system.submitPackagingRequest(null, "Large", 10));
        assertFalse(system.submitPackagingRequest("Box", null, 10));
    }

    @Test
    public void testTrackExistingRequest() {
        AjexPackingSystem system = new AjexPackingSystem();
        system.submitPackagingRequest("Box", "Large", 10);

        assertEquals("Pending", system.trackRequest(1));
    }

    @Test
    public void testTrackInvalidRequest() {
        AjexPackingSystem system = new AjexPackingSystem();

        assertEquals("Request not found", system.trackRequest(1));
    }

    // Create Delivery Request tests

    @Test
    public void testCreateDeliveryRequestSuccess() {
        AjexPackingSystem system = new AjexPackingSystem();
        system.submitPackagingRequest("Box", "Large", 10);

        String result = system.createDeliveryRequest(1);

        assertEquals("Delivery request created successfully", result);
        assertEquals("In Progress", system.trackRequest(1));
        assertEquals(1, system.deliveries.size());
        assertEquals("1", system.deliveries.get(0)[1]);
        assertEquals(20, system.getStock("Box", "Large"));
    }

    @Test
    public void testCreateDeliveryRequestNotFound() {
        AjexPackingSystem system = new AjexPackingSystem();

        assertEquals("Request not found", system.createDeliveryRequest(1));
        assertEquals(0, system.deliveries.size());
    }

    @Test
    public void testCreateDeliveryRequestStockNotAvailable() {
        AjexPackingSystem system = new AjexPackingSystem();
        system.submitPackagingRequest("Box", "Large", 31);

        assertEquals("Stock not available", system.createDeliveryRequest(1));
        assertEquals("Pending", system.trackRequest(1));
        assertEquals(0, system.deliveries.size());
    }

    @Test
    public void testCreateDeliveryRequestTwice() {
        AjexPackingSystem system = new AjexPackingSystem();
        system.submitPackagingRequest("Envelope", "Small", 5);

        system.createDeliveryRequest(1);

        assertEquals("Request is not pending", system.createDeliveryRequest(1));
        assertEquals(1, system.deliveries.size());
    }

    @Test
    public void testViewPendingRequests() {
        AjexPackingSystem system = new AjexPackingSystem();
        system.submitPackagingRequest("Box", "Large", 10);
        system.submitPackagingRequest("Envelope", "Small", 5);

        system.createDeliveryRequest(1);

        assertEquals(1, system.viewPendingRequests().size());
        assertEquals("2", system.viewPendingRequests().get(0)[0]);
    }

    @Test
    public void testEachSizeHasItsOwnStock() {
        AjexPackingSystem system = new AjexPackingSystem();
        system.submitPackagingRequest("Box", "Large", 30);

        system.createDeliveryRequest(1);

        assertEquals(0, system.getStock("Box", "Large"));
        assertEquals(50, system.getStock("Box", "Small"));
        assertEquals(40, system.getStock("Box", "Medium"));
    }

    @Test
    public void testUnknownTypeOrSize() {
        AjexPackingSystem system = new AjexPackingSystem();
        system.submitPackagingRequest("Bag", "Large", 1);

        assertEquals("Stock not available", system.createDeliveryRequest(1));
    }
    
    @Test
    public void testDeliverRequestSuccess() {
        AjexPackingSystem system = new AjexPackingSystem();   
        system.submitPackagingRequest("Box", "Small", 5);   
        system.createDeliveryRequest(1);
   
        String result = system.deliverRequest(1);
    
        assertEquals("Request delivered successfully", result);    
        assertEquals("Delivered", system.trackRequest(1));   
        assertEquals("Delivered", system.deliveries.get(0)[2]);
    }

    @Test
    public void testDeliverRequestNotFound() {   
        AjexPackingSystem system = new AjexPackingSystem();   
        assertEquals("Request not found", system.deliverRequest(999));
    }

    @Test
    public void testDeliverPendingRequest() {  
        AjexPackingSystem system = new AjexPackingSystem();   
        system.submitPackagingRequest("Box", "Small", 5);
  
        assertEquals("Request is not in progress", system.deliverRequest(1));  
        assertEquals("Pending", system.trackRequest(1));
    }

    @Test
    public void testDeliverRequestTwice() { 
        AjexPackingSystem system = new AjexPackingSystem();  
        system.submitPackagingRequest("Box", "Small", 5);
        system.createDeliveryRequest(1); 
        system.deliverRequest(1);
  
        assertEquals("Request is not in progress", system.deliverRequest(1));   
        assertEquals("Delivered", system.trackRequest(1));
    }
}
