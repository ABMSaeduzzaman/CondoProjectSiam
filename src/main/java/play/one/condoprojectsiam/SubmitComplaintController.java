package play.one.condoprojectsiam;

public class SubmitComplaintController {

    private String residentName;
    private String apartmentNo;
    private String complaintTopic;
    private String complaintTime;

    public SubmitComplaintController(String residentName, String apartmentNo, String complaintTopic, String complaintTime) {
        this.residentName = residentName;
        this.apartmentNo = apartmentNo;
        this.complaintTopic = complaintTopic;
        this.complaintTime = complaintTime;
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

    public String getComplaintTopic() {
        return complaintTopic;
    }

    public void setComplaintTopic(String complaintTopic) {
        this.complaintTopic = complaintTopic;
    }

    public String getComplaintTime() {
        return complaintTime;
    }

    public void setComplaintTime(String complaintTime) {
        this.complaintTime = complaintTime;
    }

    @Override
    public String toString() {
        return "SubmitComplaintController{" +
                "residentName='" + residentName + '\'' +
                ", apartmentNo='" + apartmentNo + '\'' +
                ", complaintTopic='" + complaintTopic + '\'' +
                ", complaintTime='" + complaintTime + '\'' +
                '}';
    }


}
