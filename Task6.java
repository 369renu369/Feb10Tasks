import java.util.*;

class Person {
    String name;
    Person(String name) {
        this.name = name;
    }
}

class Doctor extends Person {
    String specialization;
    List<Patient> patients = new ArrayList<>(); 
    List<String> appointments = new ArrayList<>();

    Doctor(String name, String specialization) {
        super(name);
        this.specialization = specialization;
    }

    void assignPatient(Patient p) {
        patients.add(p);
        appointments.add("Appointment with " + p.name);
    }

    void dischargePatient(Patient p) {
        patients.remove(p);
        appointments.remove("Appointment with " + p.name);
        System.out.println(p.name + " discharged.");
    }
}

class Patient extends Person {
    Patient(String name) {
        super(name);
    }
}

class Hospital {
    List<Doctor> doctors = new ArrayList<>();

    void addDoctor(Doctor d) {
        doctors.add(d);
    }
}

public class Task6 {
    public static void main(String[] args) {
        Hospital h = new Hospital();

        Doctor d1 = new Doctor("Dr. Smith", "Cardiology");
        h.addDoctor(d1);

        Patient p1 = new Patient("John");
        Patient p2 = new Patient("Anna");

        d1.assignPatient(p1);
        d1.assignPatient(p2);

        System.out.println("Appointments: " + d1.appointments);

        d1.dischargePatient(p1);
        System.out.println("Updated Appointments: " + d1.appointments);
    }
}
