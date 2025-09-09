public class Pan {

    private  String PanNumber;
    private  String bankDetails;
    private  String investments;
    private  String aadhaarNumber;

    public Pan(String aadhaarNumber, String bankDetails, String investments, String panNumber) {
        this.aadhaarNumber = aadhaarNumber;
        this.bankDetails = bankDetails;
        this.investments = investments;
        PanNumber = panNumber;
    }

    public String getAadhaarNumber() {
        return aadhaarNumber;
    }

    public void setAadhaarNumber(String aadhaarNumber) {
        this.aadhaarNumber = aadhaarNumber;
    }

    public String getBankDetails() {
        return bankDetails;
    }

    public void setBankDetails(String bankDetails) {
        this.bankDetails = bankDetails;
    }

    public String getInvestments() {
        return investments;
    }

    public void setInvestments(String investments) {
        this.investments = investments;
    }

    public String getPanNumber() {
        return PanNumber;
    }

    public void setPanNumber(String panNumber) {
        PanNumber = panNumber;
    }

    @Override
    public String toString() {
        return "Pan{" +
                "aadhaarNumber='" + aadhaarNumber + '\'' +
                ", PanNumber='" + PanNumber + '\'' +
                ", bankDetails='" + bankDetails + '\'' +
                ", investments='" + investments + '\'' +
                '}';
    }
}
