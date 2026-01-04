package eletjatek.controller;

public class SpeedManager {

    private final int minSpeed;
    private final int maxSpeed;
    private int currentSpeed;
    private int startSpeed;

    public SpeedManager(int minSpeed, int maxSpeed, int startS) {
        this.minSpeed = minSpeed;
        this.maxSpeed = maxSpeed;
        startSpeed=startS;
        currentSpeed = startSpeed;
    }

    public void setSpeedFromSlider(int sliderValue) {
        // Ha a slider fordítva működik (nagy érték = lassú)
        this.currentSpeed = maxSpeed - sliderValue;
    }

    public int getDelay() {
        return currentSpeed;
    }

    public int getCurrentSpeed() {
        return currentSpeed;
    }
    public int getStartSpeed() {return startSpeed;}
    public int getMin() { return minSpeed; }
    public int getMax() { return maxSpeed; }
}