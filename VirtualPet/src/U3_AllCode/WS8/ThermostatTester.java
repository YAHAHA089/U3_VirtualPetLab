package U3_AllCode.WS8;

public class ThermostatTester {
    public static void main(String[] args) {
        boolean isChanged;
        Thermostat classroomA = new Thermostat(70, 2);
        isChanged = classroomA.adjust(2);
        System.out.println(isChanged);
        isChanged = classroomA.adjust(-4);
        System.out.println(isChanged);
        isChanged = classroomA.adjust(4);
        System.out.println(isChanged);
        isChanged = classroomA.adjust(2);
        System.out.println(isChanged);
        isChanged = classroomA.adjust(-5);
        System.out.println(isChanged);
        int lowest = Thermostat.getLowestTemp();
        System.out.println(lowest);
        int highest = Thermostat.getHighestTemp();
        System.out.println(highest);


    }
}
