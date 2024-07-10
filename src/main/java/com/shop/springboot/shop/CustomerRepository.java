package com.shop.springboot.shop;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Репозиторий для доступа к данным покупателей в базе данных.
 */
@Repository
public interface CustomerRepository  extends CrudRepository<Customer, Integer> {

    /**
     * Находит клиента по идентификатору.
     *
     * @param customer_Id идентификатор клиента.
     * @return список клиентов с указанным идентификатором.
     */
    @Query(nativeQuery= true, value="SELECT * FROM customer c WHERE c.customer_Id = ?")
    List<Customer> findCustomerById(int customer_Id);

    /**
     * Находит клиентов по имени.
     *
     * @param customerName имя клиента.
     * @return список клиентов с именем, содержащим указанный текст.
     */
    @Query(nativeQuery= true, value="SELECT * FROM customer c WHERE c.name like %?%")
    List<Customer> findCustomerByName(String customerName);


}
