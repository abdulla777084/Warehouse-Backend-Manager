package com.shop.springboot.shop;

import jakarta.persistence.*;

import java.util.Set;

/**
 * Класс, представляющий покупателя.
 */
@Entity
@Table(name="customer")
public class Customer {

    /**
     * Уникальный идентификатор покупателя.
     * Это поле генерируется автоматически.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int customer_Id;

    /**
     * Имя покупателя.
     */
    @Column
    private String name;

    /**
     * Пароль покупателя.
     */
    @Column
    private String password;

    /**
     * Покупки, сделанные покупателем.
     */
    @OneToMany (mappedBy = "customer" )
    Set<Purchase> purchases;

    /**
     * Конструктор для создания покупателя.
     * Создает объект класса Customer с значениями по умолчанию.
     */
    public Customer (){

        super();
    }

    /**
     * Конструктор для создания покупателя с параметрами.
     * Создает объект класса Customer
     *
     * @param name     имя покупателя.
     * @param password пароль покупателя.
     */
    public Customer(String name, String password) {
        this.name = name;
        this.password = password;
    }

    /**
     * Возвращает уникальный идентификатор покупателя.
     *
     * @return уникальный идентификатор покупателя.
     */
    public int getCustomer_Id() {
        return customer_Id;
    }

    /**
     * Устанавливает уникальный идентификатор покупателя.
     *
     * @param customer_Id уникальный идентификатор покупателя.
     */
    public void setCustomer_Id(int customer_Id) {
        this.customer_Id = customer_Id;
    }

    /**
     * Возвращает имя покупателя.
     *
     * @return имя покупателя.
     */
    public String getName() {
        return name;
    }

    /**
     * Устанавливает имя покупателя.
     *
     * @param name имя покупателя.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Возвращает пароль покупателя.
     *
     * @return пароль покупателя.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Устанавливает пароль покупателя.
     *
     * @param password пароль покупателя.
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Возвращает строковое представление объекта Customer.
     *
     * @return строковое представление объекта Customer.
     */
    @Override
    public String toString() {
        return "Customer{" + "Customer_Id=" + customer_Id + ", name='" + name + '\'' + ", password='" + password + '\'' + '}';
    }
}
