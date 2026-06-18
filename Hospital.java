class Patient {
    String name;
    String diagnosis;

    // Constructor to initialize patient info
    Patient(String name, String diagnosis) {
        this.name = name;
        this.diagnosis = diagnosis;
    }
}

public class Hospital {

    // Method to update the diagnosis by passing the Patient object
    static void updateDiagnosis(Patient p, String newDiagnosis) {
        System.out.println("--- Updating medical records ---");
        p.diagnosis = newDiagnosis;
    }

    // Method to display patient information
    static void displayPatient(Patient p) {
        System.out.println("Patient Name: " + p.name);
        System.out.println("Diagnosis:    " + p.diagnosis);
        System.out.println("-----------------------------");
    }

    public static void main(String[] args) {
        // 1. Create a Patient object
        Patient pt = new Patient("Amit Sharma", "Viral Fever");
        
        System.out.println("Initial Information:");
        displayPatient(pt);

        // 2. Pass the object to update the diagnosis
        updateDiagnosis(pt, "Recovered");

        // 3. Display the updated information
        System.out.println("Updated Information:");
        displayPatient(pt);
    }
}