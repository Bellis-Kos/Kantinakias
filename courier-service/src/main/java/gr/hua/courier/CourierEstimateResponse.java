package gr.hua.courier;

public class CourierEstimateResponse{
    private double straightDistanceKm;
    private double roadDistanceKm;
    private int travelTimeMinutes;
    private int estimatedDeliveryMinutes;

    //Constructor
    public CourierEstimateResponse(double straightDistanceKm, double roadDistanceKm, int travelTimeMinutes, int estimatedDeliveryMinutes) {
        this.straightDistanceKm = straightDistanceKm;
        this.roadDistanceKm = roadDistanceKm;
        this.travelTimeMinutes = travelTimeMinutes;
        this.estimatedDeliveryMinutes = estimatedDeliveryMinutes;
    }

    //Getters
    public double getStraightDistanceKm() {
        return straightDistanceKm;
    }

    public double getRoadDistanceKm() {
        return roadDistanceKm;
    }

    public int getTravelTimeMinutes() {
        return travelTimeMinutes;
    }

    public int getEstimatedDeliveryMinutes() {
        return estimatedDeliveryMinutes;
    }
}
    
