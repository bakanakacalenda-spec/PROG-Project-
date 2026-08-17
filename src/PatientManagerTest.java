
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PatientManagerTest {
    private PatientManager manager;

    @BeforeEach
    public void setUp() {
        manager = new PatientManager();
    }

    @Test
    public void testRegisterPatient() {
        Patient patient = new Patient("P001", "John", "Doe", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        assertTrue(manager.registerPatient(patient));
        assertEquals(1, manager.getPatientList().size());
    }
    @Test
    public void testPreventDuplicatePatientId() {
        Patient p1 = new Patient("P001", "John", "Doe", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P001", "Jane", "Smith", 25, "Female", "Fever", PatientCategory.OUTPATIENT);

        manager.registerPatient(p1);
        assertFalse(manager.registerPatient(p2)); // Should fail because ID P001 already exists
    }
    @Test
    public void testSearchPatient() {
        Patient patient = new Patient("P002", "Alice", "Brown", 40, "Female", "Asthma", PatientCategory.OUTPATIENT);
        manager.registerPatient(patient);

        Patient found = manager.searchPatient("P002");
        assertNotNull(found);
        assertEquals("Alice", found.getFirstName());
    }

    @Test
    public void testUpdatePatientDetails() {
        Patient patient = new Patient("P003", "Bob", "White", 50, "Male", "Diabetes", PatientCategory.OUTPATIENT);
        manager.registerPatient(patient);

        boolean updated = manager.updatePatient("P003", "Robert", "White", 51, "Controlled Diabetes");
        assertTrue(updated);
        assertEquals("Robert", manager.searchPatient("P003").getFirstName());
    }
    @Test
    public void testDeletePatient() {
        Patient patient = new Patient("P004", "Charlie", "Green", 20, "Male", "Cold", PatientCategory.OUTPATIENT);
        manager.registerPatient(patient);

        assertTrue(manager.deletePatient("P004"));
        assertNull(manager.searchPatient("P004"));
    }
    @Test
    public void testAllocateAndReleaseBed() {
        Inpatient inpatient = new Inpatient("P005", "David", "Black", 60, "Male", "Surgery", 1, 5);
        manager.registerPatient(inpatient);

        assertTrue(manager.allocateBedToPatient("P005", 5));
        assertFalse(manager.allocateBedToPatient("P005", 5)); // Bed 5 is now occupied, should return false

        assertTrue(manager.releaseBed(5));
        assertTrue(manager.getWard().isBedAvailable(5)); // Bed 5 is now empty again
    }

    @Test
    public void testPreventOccupiedBedAllocation() {
        Inpatient p1 = new Inpatient("P006", "Eve", "Blue", 28, "Female", "Observe", 1, 2);
        Inpatient p2 = new Inpatient("P007", "Frank", "Yellow", 35, "Male", "Observe", 1, 2);

        manager.registerPatient(p1);
        manager.registerPatient(p2);

        manager.allocateBedToPatient("P006", 2);
        assertFalse(manager.allocateBedToPatient("P007", 2)); // Should fail because bed 2 is occupied
    }
    @Test
    public void testSortPatientsByLastName() {
        Patient p1 = new Patient("P001", "Zack", "Zimmerman", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P002", "Adam", "Adams", 25, "Male", "Cold", PatientCategory.OUTPATIENT);

        manager.registerPatient(p1);
        manager.registerPatient(p2);

        manager.sortPatientsByLastName();

        assertEquals("Adams", manager.getPatientList().get(0).getLastName());
        assertEquals("Zimmerman", manager.getPatientList().get(1).getLastName());
    }
}