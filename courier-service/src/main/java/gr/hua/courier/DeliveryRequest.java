/*Klash pou dexetai ta stoixeia mias paraggelias pou stelnei to Kantinakias 
sto Courier Service. Exei setters kai getters gia na mpoorei na diavasei to 
String dedomena apo to JSON */

package gr.hua.courier;

//DTO(= antikeimeno metaforas dedomenwn) me ta stoixeia pou stelnei i efarmogi gia mia paradosi
public class DeliveryRequest {
    private Long orderId;
    private String deliveryAddress;

    //Kenos constructor gia anagnwsh JSON
    public DeliveryRequest() {
    }

    //Constructor me stoixeia paradosis
    public DeliveryRequest(long orderId, String deliveryAddress) {
        this.orderId = orderId;
        this.deliveryAddress = deliveryAddress;
    }

    //Getters
    public Long getOrderId() {
        return orderId;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    //Setters
    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }
}


