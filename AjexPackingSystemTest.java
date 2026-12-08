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
}
