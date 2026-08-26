
import java.util.Scanner;

import com.zeroc.Ice.Communicator;
import com.zeroc.Ice.ObjectAdapter;
import com.zeroc.Ice.Util;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        IotManager object = new IotManager();

        Communicator communicator = Util.initialize(args, "iotManager.cfg");

        ObjectAdapter adapter = communicator.createObjectAdapter("IotManager");

        adapter.add(object, Util.stringToIdentity("IotService"));
        adapter.activate();

        Scanner scanner = new Scanner(System.in);

        String line;

        while ((line = scanner.nextLine()) !=null ) {
            switch (line) {
                case "start":
                    object.start(); 
                    break;
                case "stop":
                    object.stop(); 
                    break;
                default:
                    throw new AssertionError();
            }
        }

        communicator.waitForShutdown();
      
    }
}
