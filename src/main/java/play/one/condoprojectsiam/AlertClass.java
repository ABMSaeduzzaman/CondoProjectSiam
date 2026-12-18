package play.one.condoprojectsiam;

public class AlertClass {

     private String residentName;
     private String apartmentNo;

    public AlertClass(String residentName, String apartmentNo) {
        this.residentName = residentName;
        this.apartmentNo = apartmentNo;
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

    @Override
    public String toString() {
        return "AlertClass{" +
                "residentName='" + residentName + '\'' +
                ", apartmentNo='" + apartmentNo + '\'' +
                '}';
    }



}
