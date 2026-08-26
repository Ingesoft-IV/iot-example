
import java.util.Map;

import com.zeroc.Ice.Current;

import iotCommons.ISensorPrx;
import iotCommons.IotServices;

public class IotManager implements IotServices {

    private ISensorPrx sensor;
    private Map<String, ISensorPrx> sensors;

    @Override
    public void registerSensor(ISensorPrx arg0, Current arg1) {
        this.sensor = arg0;
        sensors.put(arg0.ice_id(), arg0);
        System.out.println("Sensor registed");
    }

    @Override
    public void saveMeasurement(double measure, Current arg1){
        System.out.println("Measure: "+ measure);
    }
    
    public void start(){
        if(sensor != null){
            sensor.start();
        }else{
            System.out.println("Sensor no conected");
        }
    }

    public void stop(){
        if(sensor !=null){
            sensor.stop();
        }else{
            System.out.println("Sensor no conected");
        }
    }

    
}
