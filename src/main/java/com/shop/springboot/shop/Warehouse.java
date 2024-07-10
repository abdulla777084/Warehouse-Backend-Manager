package com.shop.springboot.shop;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;

import java.time.*;
import java.util.Set;

/**
 * Класс, представляющий склад.
 */
@Entity
@Table(name="warehouse")
public class Warehouse {

    /**
     * Уникальный идентификатор склада.
     * Это поле генерируется автоматически.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int warehouse_Id;

    /**
     * Локация склада.
     */
    @Column
    private String location;

    /**
     * Статус склада.
     * 0 - Склад доступен/работает
     * 1 - Склад недоступен/не работает
     */
    @Column
    private Integer w_status;

    /**
     * Дата и время создания склада.
     */
    @Column
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime created_at;

    /**
     * Дата и время последнего обновления информации о складе.
     */
    @Column
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime updated_at;

    /**
     * Продукты, хранящиеся на складе.
     */
    @OneToMany (mappedBy = "warehouse" )
    Set<Product> products;

    /**
     * Конструктор для создания склада продуктов.
     * Создает объект класса Warehouse с значениями по умолчанию.
     */
    public Warehouse (){

        super();
    }

    /**
     * Конструктор для создания склада продуктов с параметрами.
     * Создает объект класса Warehouse.
     *
     * @param location   локация склада.
     * @param w_status   статус склада.
     * @param created_at дата и время создания склада.
     * @param updated_at дата и время последнего обновления склада.
     */
    public Warehouse(String location, Integer w_status, LocalDateTime created_at, LocalDateTime updated_at) {
        this.location = location;
        this.w_status = w_status;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }

    /**
     * Возвращает уникальный идентификатор склада.
     *
     * @return уникальный идентификатор склада.
     */
    public int getWarehouse_Id() {return warehouse_Id;}

    /**
     * Устанавливает уникальный идентификатор склада.
     *
     * @param warehouse_Id уникальный идентификатор склада.
     */
    public void setWarehouse_Id(int warehouse_Id) {
        this.warehouse_Id = warehouse_Id;
    }

    /**
     * Возвращает локация склада.
     *
     * @return локация склада.
     */
    public String getLocation() {
        return location;
    }

    /**
     * Устанавливает локация склада.
     *
     * @param location локация склада.
     */
    public void setLocation(String location) {
        this.location = location;
    }

    /**
     * Возвращает статус склада.
     *
     * @return статус склада.
     */
    public Integer getW_status() {
        return w_status;
    }

    /**
     * Устанавливает статус склада.
     *
     * @param w_status статус склада.
     */
    public void setW_status(Integer w_status) {
        this.w_status = w_status;
    }

    /**
     * Возвращает дату и время создания склада.
     *
     * @return дата и время создания склада.
     */
    public LocalDateTime getCreated_at() {
        return created_at;
    }

    /**
     * Устанавливает дату и время создания склада.
     *
     * @param created_at дата и время создания склада.
     */
    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    /**
     * Возвращает дату и время последнего обновления склада.
     *
     * @return дата и время последнего обновления склада.
     */
    public LocalDateTime getUpdated_at() {
        return updated_at;
    }

    /**
     * Устанавливает дату и время последнего обновления склада.
     *
     * @param updated_at дата и время последнего обновления склада.
     */
    public void setUpdated_at(LocalDateTime updated_at) {this.updated_at = updated_at;}

    /**
     * Возвращает строковое представление объекта Warehouse.
     *
     * @return строковое представление объекта Warehouse.
     */
    @Override
    public String toString() {
        return "Warehouse{" + "warehouse_Id=" + warehouse_Id + ", location='" + location + '\'' + ", w_status=" + w_status + ", created_at=" + created_at + ", updated_at=" + updated_at + '}';
    }

}