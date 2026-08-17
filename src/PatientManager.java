
    import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

    public class PatientManager {
        private List<Patient> patientList;
        private Ward ward;

        public PatientManager() {
            this.patientList = new ArrayList<>();
            this.ward = new Ward();
        }

        public Ward getWard() {
            return ward;
        }

        public boolean isDuplicateId(String patientId) {
            for (Patient p : patientList) {
                if (p.getPatientId().equalsIgnoreCase(patientId)) {
                    return true;
                }
            }
            return false;
        }
        public boolean registerPatient(Patient patient) {
            if (isDuplicateId(patient.getPatientId())) {
                System.out.println("Error: Patient ID " + patient.getPatientId() + " already exists!");
                return false;
            }
            patientList.add(patient);
            System.out.println("Patient registered successfully!");
            return true;
        }
        public Patient searchPatient(String patientId) {
            for (Patient p : patientList) {
                if (p.getPatientId().equalsIgnoreCase(patientId)) {
                    return p;
                }
            }
            return null;
        }
        public boolean updatePatient(String patientId, String newFirstName, String newLastName, int newAge, String newCondition) {
            Patient p = searchPatient(patientId);
            if (p != null) {
                p.setFirstName(newFirstName);
                p.setLastName(newLastName);
                p.setAge(newAge);
                p.setMedicalCondition(newCondition);
                System.out.println("Patient details updated successfully!");
                return true;
            }
            System.out.println("Error: Patient not found!");
            return false;
        }

        public boolean deletePatient(String patientId) {
            Patient p = searchPatient(patientId);
            if (p != null) {
                patientList.remove(p);
                System.out.println("Patient removed successfully!");
                return true;
            }
            System.out.println("Error: Patient not found!");
            return false;
        }
        public boolean allocateBedToPatient(String patientId, int bedNum) {
            Patient p = searchPatient(patientId);
            if (p == null) {
                System.out.println("Error: Patient ID not found!");
                return false;
            }
            if (p.getCategory() != PatientCategory.INPATIENT) {
                System.out.println("Error: Only Inpatients can be allocated a bed!");
                return false;
            }
            if (ward.allocateBed(bedNum, patientId)) {
                System.out.println("Bed " + bedNum + " allocated to Patient " + patientId + " successfully!");
                return true;
            } else {
                System.out.println("Error: Bed " + bedNum + " is either invalid or already occupied!");
                return false;
            }
        }
        public boolean releaseBed(int bedNum) {
            if (ward.releaseBed(bedNum)) {
                System.out.println("Bed " + bedNum + " released successfully!");
                return true;
            } else {
                System.out.println("Error: Bed " + bedNum + " is invalid or already empty!");
                return false;
            }
        }
        public void sortPatientsByLastName() {
            Collections.sort(patientList, Comparator.comparing(Patient::getLastName));
            System.out.println("Patients sorted by Last Name.");
        }
        public void displayAllPatients() {
            if (patientList.isEmpty()) {
                System.out.println("No patients registered.");
                return;
            }
            System.out.println("\n--- ALL REGISTERED PATIENTS ---");
            for (Patient p : patientList) {
                p.displayDetails();
            }
        }
        public void displayOccupancyReport() {
            int totalBeds = 20;
            int occupied = ward.getOccupiedBedCount();
            int available = totalBeds - occupied;
            double percentage = ((double) occupied / totalBeds) * 100;

            System.out.println("\n--- WARD OCCUPANCY REPORT ---");
            System.out.println("Total Registered Patients: " + patientList.size());
            System.out.println("Total Occupied Beds: " + occupied);
            System.out.println("Total Available Beds: " + available);
            System.out.printf("Ward Occupancy Percentage: %.2f%%\n", percentage);
        }

        public List<Patient> getPatientList() {
            return patientList;
        }
    }

