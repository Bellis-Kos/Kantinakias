package gr.hua.courier;

import org.springframework.stereotype.Service;

//Periexei logiki gia upologismo xronou paradoshs
/*Enimerwnei to Spring oti auth h klash einai upeuthini gia ti logiki tis
efarmogis kai prepei na th diaxeirizetai*/
@Service 
public class CourierService {
    //Ypologismos sunolikou ektimomenou xronou paradoshs se lepta
    public int calculateEstimatedTime(int preparationTime, int courierWaitingTime, int travelTime) {
        //Elegxos arnhtikou xronou
        if (preparationTime < 0 || courierWaitingTime < 0 || travelTime < 0) {
            throw new IllegalArgumentException("Time cannot be negative.");
        }

        //Ypologozei synoliko xrono paradoshs
        return preparationTime + courierWaitingTime + travelTime;
    }

    //Ypologismos xronou metakinisis se lepta me vasi ta xiliometra
    public int calculateTravelTime(double distanceKm){
        double averageSpeed = 20.0;
        double travelTime = (distanceKm / averageSpeed) * 60;
        return (int) Math.ceil(travelTime);
    }

    //Ypologismos apostasis metaksi 2 shmeiwn se km
    public double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        //lat1, lon1: suntetagmenes katastimatos
        //lat2, lon2: suntetagmenes pelati

        //Elegxei an oi suntetagmenes einai egkures
        if (!Double.isFinite(lat1) || !Double.isFinite(lat2)
                || lat1 < -90 || lat1 > 90
                || lat2 < -90 || lat2 > 90
                || !Double.isFinite(lon1) || !Double.isFinite(lon2)
                || lon1 < -180 || lon1 > 180
                || lon2 < -180 || lon2 > 180) {

            throw new IllegalArgumentException("Invalid coordinates");
        }

        double earthRadius = 6371.0; // aktina tis gis se km

        //Diafores suntetagmenwn se radian
        double latDiff = Math.toRadians(lat2 - lat1);   
        double lonDiff = Math.toRadians(lon2 - lon1);

        //Typos Haversine
        double a = Math.pow(Math.sin(latDiff / 2), 2) 
                   + Math.cos(Math.toRadians(lat1)) 
                   * Math.cos(Math.toRadians(lat2)) 
                   * Math.pow(Math.sin(lonDiff / 2), 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return earthRadius * c;
    }

    //Ypoologizei proseggistika tin odiki apostasi
    public double calculateRoadDistance(double straightDistanceKm) {
        //Ypothetoume oti odiki apostasi 30% megaliteri. Suntelestis 1.3 einai paradoxi, oxi pragmatiki metrisi
        return straightDistanceKm * 1.3; 
    }

    //Dimiourgia apantisis gia mia nea paradosi
    //DeliveryRequest request: dexetai ta stoixeia tis paraggelias
    public DeliveryResponse createDelivery(DeliveryRequest request) {
        //Elegxos oti exei orderId kai dieuthinsi oxi keni 
        if(request == null || request.getOrderId() == null || request.getDeliveryAddress() == null || request.getDeliveryAddress().isBlank()) {
            throw new IllegalArgumentException("Invalid delivery request");
        }
        //Dimiourgia apantisis me to orderId kai to status tis paraggelias
        return new DeliveryResponse(request.getOrderId(), "ASSIGNED");
    }
}
