/*H klash periexei tin apantisi pou tha epistrefei to Courier Service
sto Kantinakias. Periexei to orderId kai to status tis paraggelias.Exei
setters kai getters gia na metatrepsei to Spring ta dedomena se JSON */

package gr.hua.courier;

//DTO gia tin apantisi otan dimiourgeitai mia paradosi
public class DeliveryResponse {
    
    private Long orderId;
    private String status;

    //Constructor gia tin apantisi
    public DeliveryResponse(Long orderId, String status) {
        this.orderId = orderId;
        this.status = status;
    }

    //Getters gia na metatrepsei to Spring ta dedomena se JSON
    public Long getOrderId() {
        return orderId;
    }
    
    public String getStatus() {
        return status;
    }
}