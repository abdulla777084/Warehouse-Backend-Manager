package com.shop.springboot.shop;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Класс, представляющий покупку.
 */
@Entity
@Table(name="purchase")
public class Purchase {

    /**
     * Уникальный идентификатор покупки.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int purchase_id;

    /**
     * Количество товара.
     */
    @Column
    private Integer quantity;

    /**
     * Сумма к оплате.
     */
    private Double priceToPay;

    /**
     * Оплаченная сумма.
     */
    @Column
    private Double price_paid;

    /**
     * Статус покупки.
     * 0 - Покупка находится в процессе обработки.
     * 1 - Покупка Покупка успешно завершена.
     * 2 - Покупка  не удалась.
     */
    @Column
    private Integer purch_status;

    /**
     * Дата и время создания покупки.
     */
    @Column
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime created_at;

    /**
     * Дата и время обновления информации о покупки.
     */
    @Column
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime updated_at;

    /**
     * Покупаемый продукт.
     */
    @ManyToOne
    @JoinColumn(name="product_Id")
    private Product product;


    /**
     * Покупатель, совершивший покупку.
     */
    @ManyToOne
    @JoinColumn(name="customer_Id")
    private Customer customer;


    /**
     * Конструктор для создания покупки продукта.
     * Создает объект класса Purchase с значениями по умолчанию.
     */
    public Purchase (){

        super();
    }

    /**
     * Конструктор для создания покупки продукта с параметрами.
     * Создает объект класса Purchase
     *
     * @param quantity     количество товара.
     * @param priceToPay   сумма к оплате.
     * @param price_paid   оплаченная сумма.
     * @param purch_status статус покупки.
     * @param created_at   дата и время создания покупки.
     * @param updated_at   дата и время обновления покупки.
     * @param product      продукт, связанный с покупкой.
     * @param customer     покупатель, связанный с покупкой.
     */
    public Purchase(Integer quantity, Double priceToPay,Double price_paid, Integer purch_status, LocalDateTime created_at, LocalDateTime updated_at, Product product, Customer customer) {
        this.quantity = quantity;
        this.priceToPay = priceToPay;
        this.price_paid = price_paid;
        this.purch_status = purch_status;
        this.created_at = created_at;
        this.updated_at = updated_at;
        this.product = product;
        this.customer = customer;
    }

    /**
     * Возвращает уникальный идентификатор покупки.
     *
     * @return уникальный идентификатор покупки.
     */
    public int getPurchase_id() {
        return purchase_id;
    }

    /**
     * Устанавливает уникальный идентификатор покупки.
     *
     * @param purchase_id уникальный идентификатор покупки.
     */
    public void setPurchase_id(int purchase_id) {
        this.purchase_id = purchase_id;
    }

    /**
     * Возвращает покупаемое количество товара.
     *
     * @return количество товара.
     */
    public Integer getQuantity() {
        return quantity;
    }

    /**
     * Устанавливает покупаемое количество товара.
     *
     * @param quantity количество товара.
     */
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    /**
     * Возвращает сумму к оплате.
     *
     * @return сумма к оплате.
     */
    public Double getPriceToPay() {
        return priceToPay;
    }

    /**
     * Устанавливает сумму к оплате.
     *
     * @param priceToPay сумма к оплате.
     */
    public void setPriceToPay(Double priceToPay) {
        this.priceToPay = priceToPay;
    }

    /**
     * Возвращает оплаченную сумму.
     *
     * @return оплаченная сумма.
     */
    public Double getPrice_paid() {
        return price_paid;
    }

    /**
     * Устанавливает оплаченную сумму.
     *
     * @param price_paid оплаченная сумма.
     */
    public void setPrice_paid(Double price_paid) {
        this.price_paid = price_paid;
    }

    /**
     * Возвращает статус покупки.
     *
     * @return статус покупки.
     */
    public Integer getPurch_status() {
        return purch_status;
    }

    /**
     * Устанавливает статус покупки.
     *
     * @param purch_status статус покупки.
     */
    public void setPurch_status(Integer purch_status) {
        this.purch_status = purch_status;
    }

    /**
     * Возвращает дату и время создания покупки.
     *
     * @return дата и время создания покупки.
     */
    public LocalDateTime getCreated_at() {
        return created_at;
    }

    /**
     * Устанавливает дату и время создания покупки.
     *
     * @param created_at дата и время создания покупки.
     */
    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    /**
     * Возвращает дату и время обновления покупки.
     *
     * @return дата и время обновления покупки.
     */
    public LocalDateTime getUpdated_at() {
        return updated_at;
    }

    /**
     * Устанавливает дату и время обновления покупки.
     *
     * @param updated_at дата и время обновления покупки.
     */
    public void setUpdated_at(LocalDateTime updated_at) {
        this.updated_at = updated_at;
    }

    /**
     * Возвращает продукт, связанный с покупкой.
     *
     * @return продукт, связанный с покупкой.
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Устанавливает продукт, связанный с покупкой.
     *
     * @param product продукт, связанный с покупкой.
     */
    public void setProduct(Product product) {
        this.product = product;
    }

    /**
     * Возвращает покупателя, связанного с покупкой.
     *
     * @return покупатель, связанный с покупкой.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Устанавливает покупателя, связанного с покупкой.
     *
     * @param customer покупатель, связанный с покупкой.
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Возвращает строковое представление объекта Purchase.
     *
     * @return строковое представление объекта Purchase.
     */
    @Override
    public String toString() {
        return "Purchase{" + "purchase_id=" + purchase_id + ", quantity=" + quantity + ", priceToPay=" + priceToPay + ", price_paid=" + price_paid + ", purch_status=" + purch_status + ", created_at=" + created_at + ", updated_at=" + updated_at + ", product=" + product + ", customer=" + customer + '}';
    }
}
