package newpharmapro;
import java.util.ArrayList;
class Pharmacy {
    private String phname;
    private Pharmacist pharmacist; // composition
    private ArrayList<Medicine> medicines; // aggregation 

    public Pharmacy(String phname,String name, String phoneNumber, String licenseNumber) {
        this.phname = phname;
        this.pharmacist = new Pharmacist(name ,phoneNumber, licenseNumber);
        this.medicines = new ArrayList<>();
    }
    public String getName() {
        return phname;
    }
    public void setName(String name) {
        this.phname = name;
    }
    public Pharmacist getPharmacist() {
        return pharmacist;
    }
    public void setPharmacist(Pharmacist pharmacist) {
        this.pharmacist = pharmacist;
    }   
    public void addMedicine(Medicine medicine) {
        medicines.add(medicine);
    }
    public void removeMedicine(Medicine medicine) {
        medicines.remove(medicine);
    }
    public ArrayList<Medicine> getMedicines() {  
        return medicines;
    }
    @Override
    public String toString() {
        return "Pharmacy{" + "phname=" + phname + ", pharmacist=" + pharmacist + ", medicines=" + medicines + '}';
    }
}