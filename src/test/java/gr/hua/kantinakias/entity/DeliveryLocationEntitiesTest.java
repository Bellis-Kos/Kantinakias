package gr.hua.kantinakias.entity;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class DeliveryLocationEntitiesTest {

    @Test
    void orderRetainsStoreAndDeliveryCoordinates() {
        User owner = new User("owner@example.com", "bcrypt-hash", Role.OWNER);
        User customer = new User("customer@example.com", "bcrypt-hash", Role.CUSTOMER);
        customer.setLatitude(new BigDecimal("37.9720000"));
        customer.setLongitude(new BigDecimal("23.7300000"));
        Store store = new Store(owner, new BigDecimal("37.9838100"), new BigDecimal("23.7275390"));
        Order order = new Order(
                customer,
                store,
                new BigDecimal("37.9755000"),
                new BigDecimal("23.7348000"));

        assertSame(owner, store.getOwner());
        assertEquals(new BigDecimal("37.9838100"), store.getLatitude());
        assertEquals(new BigDecimal("23.7275390"), store.getLongitude());
        assertEquals(new BigDecimal("37.9720000"), customer.getLatitude());
        assertEquals(new BigDecimal("23.7300000"), customer.getLongitude());
        assertSame(customer, order.getCustomer());
        assertSame(store, order.getStore());
        assertEquals(new BigDecimal("37.9755000"), order.getDeliveryLatitude());
        assertEquals(new BigDecimal("23.7348000"), order.getDeliveryLongitude());
    }
}
