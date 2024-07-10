package com.shop.springboot.shop;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Репозиторий для для доступа к данным складов в базе данных.
 */
@Repository
public interface WarehouseRepository extends CrudRepository<Warehouse,Integer> {

    //instead of memory search, does it in the database

    /**
     * Находит склады по идентификатору.
     *
     * @param warehouse_Id идентификатор склада.
     * @return список складов с указанным идентификатором.
     */
    @Query(nativeQuery= true, value="SELECT * FROM warehouse w WHERE w.warehouse_Id = ?")
    List<Warehouse> findWarehouseById(int warehouse_Id);

    /**
     * Находит склады по локации.
     *
     * @param location локация склада.
     * @return список складов с локацием, содержащим указанный текст.
     */
    @Query(nativeQuery= true, value="SELECT * FROM warehouse w WHERE w.location like %?%")
    List<Warehouse> findWarehouseByLocation(String location);
}
