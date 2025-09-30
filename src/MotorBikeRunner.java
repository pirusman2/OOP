public class MotorBikeRunner {
    public static void main(String[] args) {
        MotorBike Ducati = new MotorBike();
        MotorBike Honda = new MotorBike();

        Ducati.start();
        Honda.start();

        Ducati.setSpeed(120);
        System.out.println(Ducati.getSpeed());

        Honda.setSpeed(130);
        System.out.println(Honda.getSpeed());


    }
}
