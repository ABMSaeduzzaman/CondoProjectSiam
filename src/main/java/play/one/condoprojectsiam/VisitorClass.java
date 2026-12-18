package play.one.condoprojectsiam;

public class VisitorClass {

    private String visitorName;
    private String visitorNumber;
    private String visitorAddress;
    private String entryTime;

    public VisitorClass(String visitorName, String visitorNumber, String visitorAddress, String entryTime) {
        this.visitorName = visitorName;
        this.visitorNumber = visitorNumber;
        this.visitorAddress = visitorAddress;
        this.entryTime = entryTime;
    }

    public String getVisitorName() {
        return visitorName;
    }

    public String getVisitorNumber() {
        return visitorNumber;
    }

    public String getVisitorAddress() {
        return visitorAddress;
    }

    public String getEntryTime() {
        return entryTime;
    }

    public void setVisitorName(String visitorName) {
        this.visitorName = visitorName;
    }

    public void setVisitorNumber(String visitorNumber) {
        this.visitorNumber = visitorNumber;
    }

    public void setVisitorAddress(String visitorAddress) {
        this.visitorAddress = visitorAddress;
    }

    public void setEntryTime(String entryTime) {
        this.entryTime = entryTime;
    }

    @Override
    public String toString() {
        return "VisitorClass{" +
                "visitorName='" + visitorName + '\'' +
                ", visitorNumber='" + visitorNumber + '\'' +
                ", visitorAddress='" + visitorAddress + '\'' +
                ", entryTime='" + entryTime + '\'' +
                '}';
    }


}
