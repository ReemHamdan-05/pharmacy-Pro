package newpharmapro;
// class pharmacist (inherits from Person) :
class Pharmacist extends Person {  
    private String licenseNumber;  

    public Pharmacist(String name, String phoneNumber, String licenseNumber) {
        super(name, phoneNumber);
        this.licenseNumber = licenseNumber;
    }
    public String getLicenseNumber() {
        return licenseNumber;
    }
    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }
    @Override
    public String toString() {
        return super.toString() + ", License: " + licenseNumber;
    }
}