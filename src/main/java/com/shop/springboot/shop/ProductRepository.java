package com.shop.springboot.shop;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Репозиторий для доступа к данным продуктов в базе данных.
 */
@Repository
public interface ProductRepository extends CrudRepository<Product,Integer> {

    //instead of memory search, does it in the database

    /**
     * Находит продукт по идентификатору.
     *
     * @param product_Id идентификатор продукта.
     * @return список продуктов с указанным идентификатором.
     */
    @Query(nativeQuery= true, value="SELECT * FROM product pt WHERE pt.product_Id=?")
    List<Product> findProductById(int product_Id);

    /**
     * Находит продукты по имени.
     *
     * @param productName имя продукта.
     * @return список продуктов с именем, содержащим указанный текст.
     */
    @Query(nativeQuery= true, value="SELECT * FROM product pt WHERE pt.product_name like %?%")
    List<Product> findProductByName(String productName);


}
