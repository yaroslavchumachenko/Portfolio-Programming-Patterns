package be.kdg.portfolio.ex1.model;

public class TrafficLight {
    private TrafficLightStatus trafficLightStatus;
    private TrafficLightColor trafficLightColor;
    private boolean trafficLightFlashing = false;

    public TrafficLight() {
        this(false);
    }
    public TrafficLight(boolean status) {
        setTrafficLightStatus (status);
    }
    public void setTrafficLightStatus (boolean status) {
        if (status) {
            this.trafficLightStatus = TrafficLightStatus.LIGHT_ON;
            this.trafficLightColor = TrafficLightColor.TL_RED;
        } else this.trafficLightStatus = TrafficLightStatus.LIGHT_OFF;
    }


    public TrafficLightStatus getTrafficLightStatus() {
        return trafficLightStatus;
    }
    public TrafficLightColor getTrafficLightColor() {
        return trafficLightColor;
    }
    public void nextColor () {
        if(trafficLightStatus == TrafficLightStatus.LIGHT_ON) {
            switch (trafficLightColor) {
                case TL_GREEN:
                    trafficLightColor = TrafficLightColor.TL_YELLOW;
                    break;
                case TL_YELLOW:
                    trafficLightColor = TrafficLightColor.TL_RED;
                    break;
                case TL_RED:
                    trafficLightColor = TrafficLightColor.TL_GREEN;
                    break;
            }
        }
    }
}
