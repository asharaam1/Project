import java.util.*;

//!MARWA
// Patient class representing a patient in the hospital
class Patient {
    String name;
    int id;
    int priority;

    public Patient(String name, int id, int priority) {
        this.name = name;
        this.id = id;
        this.priority = priority;
    }
}

// Doctor class representing a doctor in the hospital
class Doctor {
    String name;

    int id;
    LinkedList<Appointment> appointments;

    public Doctor(String name, int id) {
        this.name = name;
        this.id = id;
        this.appointments = new LinkedList<>();
    }
}

// Appointment class representing an appointment
class Appointment {
    Patient patient;
    String date;

    public Appointment(Patient patient, String date) {
        this.patient = patient;
        this.date = date;
    }
}

// ! INASS
// Hospital class containing all functionalities
class Hospital {
    List<Patient> patients = new ArrayList<>();
    Stack<String> actions = new Stack<>();
    PriorityQueue<Patient> emergencyQueue = new PriorityQueue<>((a, b) -> b.priority - a.priority);
    Map<Integer, Doctor> doctors = new HashMap<>();
    Map<Patient, List<Doctor>> patientDoctorGraph = new HashMap<>();

    // Register a new patient
    public void registerPatient(String name, int id, int priority) {
        Patient newPatient = new Patient(name, id, priority);
        patients.add(newPatient);
        actions.push("Registered patient " + name);
        System.out.println("Patient registered: " + name);
    }

    // Register a new doctor
    public void registerDoctor(String name, int id) {
        Doctor newDoctor = new Doctor(name, id);
        doctors.put(id, newDoctor);
        actions.push("Registered doctor " + name);
        System.out.println("Doctor registered: " + name);
    }

    // Schedule an appointment
    public void scheduleAppointment(int doctorId, int patientId, String date) {
        Doctor doctor = doctors.get(doctorId);
        Patient patient = patients.stream().filter(p -> p.id == patientId).findFirst().orElse(null);

        if (doctor != null && patient != null) {
            Appointment newAppointment = new Appointment(patient, date);
            doctor.appointments.add(newAppointment);
            actions.push("Scheduled appointment for " + patient.name);
            System.out
                    .println("Appointment scheduled for " + patient.name + " with Dr. " + doctor.name + " on " + date);
        } else {
            System.out.println("Doctor or patient not found.");
        }
    }

    // !AIZAZ
    // Add a patient to the emergency queue
    public void addToEmergencyQueue(int patientId) {
        Patient patient = patients.stream().filter(p -> p.id == patientId).findFirst().orElse(null);
        if (patient != null) {
            emergencyQueue.add(patient);
            actions.push("Added to emergency queue: " + patient.name);
            System.out.println("Added " + patient.name + " to emergency queue.");
        } else {
            System.out.println("Patient not found.");
        }
    }

    // Refer a patient to a doctor
    public void referPatientToDoctor(int patientId, int doctorId) {
        Patient patient = patients.stream().filter(p -> p.id == patientId).findFirst().orElse(null);
        Doctor doctor = doctors.get(doctorId);

        if (patient != null && doctor != null) {
            patientDoctorGraph.computeIfAbsent(patient, k -> new ArrayList<>()).add(doctor);
            actions.push("Referred patient " + patient.name + " to Dr. " + doctor.name);
            System.out.println("Referred " + patient.name + " to Dr. " + doctor.name);
        } else {
            System.out.println("Doctor or patient not found.");
        }
    }

    // Undo last action
    public void undoLastAction() {
        if (!actions.isEmpty()) {
            System.out.println("Undoing action: " + actions.pop());
        } else {
            System.out.println("No actions to undo.");
        }
    }

    // Display department structure (Tree structure example)
    public void displayDepartmentStructure() {
        System.out.println("Hospital Departments:");
        System.out.println(" - General Medicine");
        System.out.println("   - Pediatrics");
        System.out.println("   - Cardiology");
        System.out.println(" - Surgery");
        System.out.println("   - Orthopedics");
        System.out.println("   - Neurology");
    }
}

// !AYESHA
public class HospitalManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Hospital hospital = new Hospital();

        while (true) {
            System.out.println("\n--- Hospital Management System ---");
            System.out.println("1. Register Patient");
            System.out.println("2. Register Doctor");
            System.out.println("3. Schedule Appointment");
            System.out.println("4. Add to Emergency Queue");
            System.out.println("5. Refer Patient to Doctor");
            System.out.println("6. Undo Last Action");
            System.out.println("7. Display Department Structure");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter patient name: ");
                    String pName = scanner.nextLine();
                    System.out.print("Enter patient ID: ");
                    int pId = scanner.nextInt();
                    System.out.print("Enter priority (1-10): ");
                    int priority = scanner.nextInt();
                    hospital.registerPatient(pName, pId, priority);
                    break;

                // ! Asha
                case 2:
                    System.out.print("Enter doctor name: ");
                    String dName = scanner.nextLine();
                    System.out.print("Enter doctor ID: ");
                    int dId = scanner.nextInt();
                    hospital.registerDoctor(dName, dId);
                    break;

                case 3:
                    System.out.print("Enter doctor ID: ");
                    int docId = scanner.nextInt();
                    System.out.print("Enter patient ID: ");
                    int patId = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    System.out.print("Enter appointment date (YYYY-MM-DD): ");
                    String date = scanner.nextLine();
                    hospital.scheduleAppointment(docId, patId, date);
                    break;

                case 4:
                    System.out.print("Enter patient ID: ");
                    int ePatId = scanner.nextInt();
                    hospital.addToEmergencyQueue(ePatId);
                    break;

                case 5:
                    System.out.print("Enter patient ID: ");
                    int refPatId = scanner.nextInt();
                    System.out.print("Enter doctor ID: ");
                    int refDocId = scanner.nextInt();
                    hospital.referPatientToDoctor(refPatId, refDocId);
                    break;

                case 6:
                    hospital.undoLastAction();
                    break;

                case 7:
                    hospital.displayDepartmentStructure();
                    break;

                case 8:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
