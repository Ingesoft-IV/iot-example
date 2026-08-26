
import com.zeroc.Ice.Communicator;
import com.zeroc.Ice.ObjectAdapter;
import com.zeroc.Ice.ObjectPrx;
import com.zeroc.Ice.Util;

import iotCommons.ISensorPrx;
import iotCommons.IotServicesPrx;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello, World!");
        
        Communicator communicator = Util.initialize(args, "sensor.cfg");

        IotServicesPrx server = IotServicesPrx.checkedCast(
            communicator.propertyToProxy("server")
        );
        Sensor object = new Sensor(server);

        ObjectAdapter adapter = communicator.createObjectAdapter("Sensor");

        ObjectPrx prx = adapter.add(object, Util.stringToIdentity("Sensor"));
        adapter.activate();


        server.registerSensor(ISensorPrx.uncheckedCast(prx));

        communicator.waitForShutdown();

    }
}
