public class Client {
    public void run(){
        TransportFactory planeFactory = new PlaneFactory();
        Transport plane = planeFactory.createTransport();
        plane.move();

        TransportFactory carFactory = new CarFactory();
        Transport car = carFactory.createTransport();
        car.move();
    }
}
