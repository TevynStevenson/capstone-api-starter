package org.yearup.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigDecimal;

// Entity and Table annotations
//Table = order_line_items
@Entity
@Table(name = "order_line_items")
public class OrderLineItem {

    // @Id annotation to reference the Primary Key of the order_line_items table
    //@GeneratedValue annotation to automatically generate unique primary key values
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_line_item_id")
    private int orderLineItemId;

    @Column(name = "product_id")
    private int productId;

    @Column(name = "sales_price")
    private BigDecimal salesPrice;

    @Column(name = "quantity")
    private int quantity;

    @Column(name = "discount")
    private BigDecimal discount;

    //So one order can hold many orderlineItems
    //@JoinColumn to connect the two tables-- nullable = false so the relationship cant be empty
    //@Json ignore to prevtn circular references
    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    @JsonIgnore
    private Order order;

    // Default Constructor
    //Needed to create entity objects
    public OrderLineItem() {
    }

    // Constructor
    public OrderLineItem(int orderLineItemId,
                         int productId,
                         BigDecimal salesPrice,
                         int quantity,
                         BigDecimal discount) {
        this.orderLineItemId = orderLineItemId;
        this.productId = productId;
        this.salesPrice = salesPrice;
        this.quantity = quantity;
        this.discount = discount;
    }

    // Getters and Setters
    public int getOrderLineItemId() {
        return orderLineItemId;
    }

    public void setOrderLineItemId(int orderLineItemId) {
        this.orderLineItemId = orderLineItemId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public BigDecimal getSalesPrice() {
        return salesPrice;
    }

    public void setSalesPrice(BigDecimal salesPrice) {
        this.salesPrice = salesPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}
