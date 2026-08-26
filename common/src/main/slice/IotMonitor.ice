module iotCommons{
    interface ISensor{
        void start();
        void stop();
    }
    interface IotServices{
        void registerSensor(ISensor* sensor);
        void saveMeasurement(double measure);
    }
}