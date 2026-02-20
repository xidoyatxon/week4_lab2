public class Temperature_sensor {
    private String location;
    private double Reading;
    public Temperature_sensor(String location, double reading){
        this.location=location;
        if(reading<-50.0 || reading>50.0){
            this.Reading=0.0;
        }
        else this.Reading=reading;
    }

    public String getLocation(){
        return location;
    }
    public Double getReading(){
        return Reading;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setReading(double reading) {
       if(reading<=50.0 || reading>50.0){
           this.Reading=0.0;
       }
       else this.Reading=reading;
    }

}
