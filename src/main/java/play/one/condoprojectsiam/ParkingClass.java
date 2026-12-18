package play.one.condoprojectsiam;

public class ParkingClass {

    private String residentName;
    private String carName;
    private String parked;
    private String vacancy;

    public ParkingClass(String residentName, String carName, String parked, String vacancy) {
        this.residentName = residentName;
        this.carName = carName;
        this.parked = parked;
        this.vacancy = vacancy;
    }

    public String getResidentName() {
        return residentName;
    }

    public void setResidentName(String residentName) {
        this.residentName = residentName;
    }

    public String getCarName() {
        return carName;
    }

    public void setCarName(String carName) {
        this.carName = carName;
    }

    public String getParked() {
        return parked;
    }

    public void setParked(String parked) {
        this.parked = parked;
    }

    public String getVacancy() {
        return vacancy;
    }

    public void setVacancy(String vacancy) {
        this.vacancy = vacancy;
    }

    @Override
    public String toString() {
        return "ParkingClass{" +
                "residentName='" + residentName + '\'' +
                ", carName='" + carName + '\'' +
                ", parked='" + parked + '\'' +
                ", vacancy='" + vacancy + '\'' +
                '}';
    }

}
