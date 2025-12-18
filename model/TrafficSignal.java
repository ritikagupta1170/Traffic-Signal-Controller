package smarttraffic.model;

public class TrafficSignal {
    private String direction;
    private SignalLight light;

    public TrafficSignal(String direction) {
        this.direction = direction;
        this.light = SignalLight.RED;
    }

    public void setLight(SignalLight light) {
        this.light = light;
    }

    public SignalLight getLight() {
        return light;
    }

    public String getDirection() {
        return direction;
    }

    @Override
    public String toString() {
        return "Direction: " + direction + " | Signal: " + light;
    }
}
