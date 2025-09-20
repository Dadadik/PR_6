package practicum.texla;

public class Automobile extends Transport {
    public Automobile() {
        wheelsNumber = 4;
    }

    protected String direction;
    public String getDirection() {
        return direction;
    }

    public void turnTo(String worldSide) {
        direction = worldSide;
    }
}