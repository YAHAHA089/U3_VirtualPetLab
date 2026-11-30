package U3_AllCode.WS8;

public class Thermostat {
    private static int lowestTemp, highestTemp;
    private int initialTemp, validityRange;
    public Thermostat(int initialTemp, int validityRange){
        this.initialTemp = initialTemp;
        this.validityRange = validityRange;
    }
    public static int getLowestTemp() {
        return lowestTemp;
    }
    public static int getHighestTemp() {
        return highestTemp;
    }
    public boolean adjust(int temp) {
        if (initialTemp + temp <= possibleHighestTemp && initialTemp - temp >= possibleHighestTemp ){
            if (highestTemp < initialTemp + temp) {
                highestTemp = initialTemp + temp;
            }
            if (lowestTemp > initialTemp + temp) {
                lowestTemp = initialTemp + temp;
            }
            initialTemp += temp;
            return true;
        }
        return false;
    }
}
