package play.one.condoprojectsiam;

public class PayMaintenanceBillClass {

    private String residentName;
    private String apartmentNo;
    private String billAmount;
    private String paidStatus;

    public PayMaintenanceBillClass(String residentName, String apartmentNo, String billAmount, String paidStatus) {
        this.residentName = residentName;
        this.apartmentNo = apartmentNo;
        this.billAmount = billAmount;
        this.paidStatus = paidStatus;
    }

    public String getResidentName() {
        return residentName;
    }

    public void setResidentName(String residentName) {
        this.residentName = residentName;
    }

    public String getApartmentNo() {
        return apartmentNo;
    }

    public void setApartmentNo(String apartmentNo) {
        this.apartmentNo = apartmentNo;
    }

    public String getBillAmount() {
        return billAmount;
    }

    public void setBillAmount(String billAmount) {
        this.billAmount = billAmount;
    }

    public String getPaidStatus() {
        return paidStatus;
    }

    public void setPaidStatus(String paidStatus) {
        this.paidStatus = paidStatus;
    }

    @Override
    public String toString() {
        return "PayMaintenanceBillClass{" +
                "residentName='" + residentName + '\'' +
                ", apartmentNo='" + apartmentNo + '\'' +
                ", billAmount='" + billAmount + '\'' +
                ", paidStatus='" + paidStatus + '\'' +
                '}';
    }


}


