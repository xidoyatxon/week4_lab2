import java.util.Random;
public class Temperature_test {
    public static void main(String[] args){
        Temperature_sensor[] sensors=new Temperature_sensor[5];
        Random rand=new Random();
double total=0.0;
        for (int i = 0; i < sensors.length; i++) {
            double reading=rand.nextDouble()*120.0-60.0;
            sensors[i]=new Temperature_sensor("location "+(i+1), reading);
            total+=sensors[i].getReading();
        }
        double average = total/sensors.length;
        System.out.println("Average Temperature: "+average);
    }
}
