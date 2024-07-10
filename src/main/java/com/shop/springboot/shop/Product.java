package com.shop.springboot.shop;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;

import java.time.*;
import java.util.Set;

/**
 * Класс, представляющий продукт.
 */
@Entity
@Table(name="product")
public class Product {

    /**
     * Уникальный идентификатор продукта.
     * Это поле генерируется автоматически.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int product_Id;

    /**
     * Название продукта.
     */
    @Column
    private String product_name;

    /**
     * Цена продукта.
     */
    @Column
    private Double price;

    /**
     * Количество продукта.
     */
    @Column
    private Integer product_quantity;


    /**
     * Статус продукта.
     * 0 - Продукт недоступен.
     * 1 - Продукт в наличии
     */
    @Column
    private Integer prod_status;

    /**
     * Дата и время создания продукта.
     */
    @Column
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime created_at;

    /**
     * Дата и время последнего обновления информации о продукте.
     */
    @Column
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime updated_at;

    /**
     * Склад, на котором хранится продукт.
     */
    @ManyToOne
    @JoinColumn(name="warehouse_Id")
    private Warehouse warehouse;

    /**
     * Покупки, связанные с продуктом.
     */
    @OneToMany (mappedBy = "product" )
    Set<Purchase> purchases;

    /**
     * Конструктор для создания продукта на складе.
     * Создает объект класса Product с значениями по умолчанию.
     */
    public Product (){

        super();
    }

    /**
     * Конструктор для создания продукта на складе с параметрами.
     * Создает объект класса Product.
     *
     * @param product_name    название продукта.
     * @param price           цена продукта.
     * @param product_quantity количество продукта.
     * @param prod_status     статус продукта.
     * @param created_at      дата и время создания продукта.
     * @param updated_at      дата и время последнего обновления продукта.
     * @param warehouse       склад, на котором хранится продукт.
     */
    public Product(String product_name, Double price, Integer product_quantity, Integer prod_status, LocalDateTime created_at, LocalDateTime updated_at, Warehouse warehouse) {
        this.product_name = product_name;
        this.price = price;
        this.product_quantity = product_quantity;
        this.prod_status = prod_status;
        this.created_at = created_at;
        this.updated_at = updated_at;
        this.warehouse = warehouse;
    }

    /**
     * Возвращает уникальный идентификатор продукта.
     *
     * @return уникальный идентификатор продукта.
     */
    public int getProduct_Id() {
        return product_Id;
    }

    /**
     * Устанавливает уникальный идентификатор продукта.
     *
     * @param product_Id уникальный идентификатор продукта.
     */
    public void setProduct_Id(int product_Id) {
        this.product_Id = product_Id;
    }

    /**
     * Возвращает название продукта.
     *
     * @return название продукта.
     */
    public String getProduct_name() {
        return product_name;
    }

    /**
     * Устанавливает название продукта.
     *
     * @param product_name название продукта.
     */
    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    /**
     * Возвращает цену продукта.
     *
     * @return цена продукта.
     */
    public Double getPrice() {return price;}

    /**
     * Устанавливает цену продукта.
     *
     * @param price цена продукта.
     */
    public void setPrice(Double price) {this.price = price;}

    /**
     * Возвращает количество продукта.
     *
     * @return количество продукта.
     */
    public Integer getProduct_quantity() {return product_quantity;}

    /**
     * Устанавливает количество продукта.
     *
     * @param product_quantity количество продукта.
     */
    public void setProduct_quantity(Integer product_quantity) {this.product_quantity = product_quantity;}

    /**
     * Возвращает статус продукта.
     *
     * @return статус продукта.
     */
    public Integer getProd_status() {return prod_status;}

    /**
     * Устанавливает статус продукта.
     *
     * @param prod_status статус продукта.
     */
    public void setProd_status(Integer prod_status) {this.prod_status = prod_status;}

    /**
     * Возвращает дату и время создания продукта.
     *
     * @return дата и время создания продукта.
     */
    public LocalDateTime getCreated_at() {
        return created_at;
    }

    /**
     * Устанавливает дату и время создания продукта.
     *
     * @param created_at дата и время создания продукта.
     */
    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    /**
     * Возвращает дату и время последнего обновления продукта.
     *
     * @return дата и время последнего обновления продукта.
     */
    public LocalDateTime getUpdated_at() {
        return updated_at;
    }

    /**
     * Устанавливает дату и время последнего обновления продукта.
     *
     * @param updated_at дата и время последнего обновления продукта.
     */
    public void setUpdated_at(LocalDateTime updated_at) {
        this.updated_at = updated_at;
    }

    /**
     * Возвращает склад, на котором хранится продукт.
     *
     * @return склад, на котором хранится продукт.
     */
    public Warehouse getWarehouse() {return warehouse;}

    /**
     * Устанавливает склад, на котором хранится продукт.
     *
     * @param warehouse склад, на котором хранится продукт.
     */
    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }

    /**
     * Возвращает строковое представление объекта Product.
     *
     * @return строковое представление объекта Product.
     */
    @Override
    public String toString() {
        return "Product{" + "product_Id=" + product_Id + ", product_name='" + product_name + '\'' + ", price=" + price + ", product_quantity=" + product_quantity + ", prod_status=" + prod_status + ", created_at=" + created_at + ", updated_at=" + updated_at + ", warehouse=" + warehouse + '}';
    }
}

