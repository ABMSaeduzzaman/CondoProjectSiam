package play.one.condoprojectsiam;

public class ReportClass {

    private String securityID;
    private String securityName;
    private String incident;
    private String incidentTime;

    public ReportClass(String securityID, String securityName, String incident, String incidentTime) {
        this.securityID = securityID;
        this.securityName = securityName;
        this.incident = incident;
        this.incidentTime = incidentTime;
    }

    public String getSecurityID() {
        return securityID;
    }

    public void setSecurityID(String securityID) {
        this.securityID = securityID;
    }

    public String getSecurityName() {
        return securityName;
    }

    public void setSecurityName(String securityName) {
        this.securityName = securityName;
    }

    public String getIncident() {
        return incident;
    }

    public void setIncident(String incident) {
        this.incident = incident;
    }

    public String getIncidentTime() {
        return incidentTime;
    }

    public void setIncidentTime(String incidentTime) {
        this.incidentTime = incidentTime;
    }

    @Override
    public String toString() {
        return "ReportClass{" +
                "securityID='" + securityID + '\'' +
                ", securityName='" + securityName + '\'' +
                ", incident='" + incident + '\'' +
                ", incidentTime='" + incidentTime + '\'' +
                '}';
    }

}
