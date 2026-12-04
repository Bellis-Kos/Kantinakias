package gr.hua.courier; 

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.server.ResponseStatusException;


//Diaxeirisi aitimatwn pou aforoun to courier service
@RestController
public class CourierController {
    
    private final CourierService courierService;
    //Diavazei to API key apo to application.properties
    @Value("${courier.api-key}")
    private String apiKey;

    //Sindeei ton controller me to service pou ypologixei ton xrono paradoshs
    public CourierController(CourierService courierService) {
        this.courierService = courierService;
    }

    //Endpoint gia ton elegxo diathesimotitas tou courier service
    @GetMapping("/courier/status")
    public String getStatus() {
        return "Courier service is running!";
    }

    //Endpoint gia ton ypologismo tou sunolikou ektimomenou xronou paradoshs
    @GetMapping("/courier/estimate")
    public CourierEstimateResponse getEstimatedTime(

        //Diavazei 2 xronous kai 4 suntetagmenes pou stelnoume mesw URL
        @RequestParam int preparationTime,
        @RequestParam int courierWaitingTime,
        @RequestParam double lat1,
        @RequestParam double lon1,
        @RequestParam double lat2,
        @RequestParam double lon2) {
        
        //Ypologizei apostasi se eutheia grammh 
        double straightDistanceKm = courierService.calculateDistance(lat1, lon1, lat2, lon2);

        //Ypologizei proseggistika tin odiki apostasi
        double roadDistanceKm = courierService.calculateRoadDistance(straightDistanceKm);

        //Metatrepei tin odiki apostasi se lepta metaforas
        int travelTime = courierService.calculateTravelTime(roadDistanceKm);

        // Ypologizei ton sunoliko xrono paradoshs
        int estimatedTime = courierService.calculateEstimatedTime(preparationTime, courierWaitingTime, travelTime);

        // Dimiourgei kai epistrefei to DTO me ta apotelesmata
        return new CourierEstimateResponse(straightDistanceKm, roadDistanceKm, travelTime, estimatedTime);
    }

    //Endpoint gia dokimi ypologismou apostasis 
    @GetMapping("/courier/distance")
    public double getDistance(
        //Diavazei 4 suntetagmenes pou stelnoume mesw URL
        @RequestParam double lat1,
        @RequestParam double lon1,
        @RequestParam double lat2,
        @RequestParam double lon2) {
        
        //Kalei thn klasi me thn methodo Haversine kai upologizei apostasi se km
        return courierService.calculateDistance(lat1, lon1, lat2, lon2);
    }

    //Epistrefei HTTP 400 gia mi egkures times
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleIllegalArgumentException(IllegalArgumentException e) {
        return e.getMessage();
    }

    //Dexetai ena aitima gia nea paradosi
    @PostMapping("/courier/deliveries")
    public DeliveryResponse createDelivery(@RequestHeader(value = "X-API-KEY", required = false) String providedKey, @RequestBody DeliveryRequest request) {
        //Elegxoume an API key leipei h einai lathos
        if (providedKey == null || !apiKey.equals(providedKey)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid or missing API key.");
        }
        
        //An to kleidi einai swsto sunexizoume tin paradosi
        return courierService.createDelivery(request);
    }
    
}
