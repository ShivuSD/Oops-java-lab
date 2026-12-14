import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

class PatientRecord<T1, T2> {
    private ArrayList<T1> ids = new ArrayList<>();
    private ArrayList<T2> doctors = new ArrayList<>();

    void addRecord(T1 patientID, T2 doctorAssigned) {
        ids.add(patientID);
        doctors.add(doctorAssigned);
    }

    void displayRecord() {
        for (int i = 0; i < ids.size(); i++) {
            System.out.println("Patient ID: " + ids.get(i) + ", Doctor: " + doctors.get(i));
        }
    }
}

public class HospitalDemo {
    static void read(BufferedReader br, PatientRecord<String, String> record,
                     String idType) throws IOException {
        System.out.print("Enter " + idType + " Patient ID: ");
        String id = br.readLine();
        System.out.print("Enter Doctor Name: ");
        String doctor = br.readLine();
        record.addRecord(id, doctor);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PatientRecord<String, String> alphaRecord = new PatientRecord<>();
        PatientRecord<String, String> numericRecord = new PatientRecord<>();

        read(br, alphaRecord, "alphanumeric");
        read(br, numericRecord, "numeric");

        System.out.println("\n--- Patient Records ---");
        alphaRecord.displayRecord();
        numericRecord.displayRecord();
    }
}
