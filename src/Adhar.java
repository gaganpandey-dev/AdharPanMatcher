


public class Adhar {
    private String aadharNumber; // private is use for protection
    private String name;
    private String address;
    private String mothersName;
    private int pincode;

    public Adhar(String aadharNumber, String address, String mothersName, String name, int pincode) {
        this.aadharNumber = aadharNumber;
        this.address = address;
        this.mothersName = mothersName;
        this.name = name;
        this.pincode = pincode;
    }// parametric constructor i make here to get all thoes defined above requirement

    @Override   // tostring ko override krna bahut jaruri tha nahi toh output garbage value ke sath ata
    // output apna redable aur impurmative aa ye isliye to string ko overide kiya hu

    public String toString() {
        return "Adhar{" +
                "aadharNumber='" + aadharNumber + '\'' +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", mothersName='" + mothersName + '\'' +
                ", pincode=" + pincode +
                '}';
    }
}
