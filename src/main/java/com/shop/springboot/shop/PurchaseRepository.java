package com.shop.springboot.shop;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Репозиторий для доступа к данным покупок в базе данных.
 */
@Repository
public interface PurchaseRepository extends CrudRepository<Purchase,Integer> {

    /**
     * Находит покупки по идентификатору.
     *
     * @param purchase_Id идентификатор покупки.
     * @return список покупок с указанным идентификатором.
     */
    @Query(nativeQuery= true, value="SELECT * FROM purchase p WHERE p.purchase_Id = ?")
    List<Purchase> findPurchaseById(int purchase_Id);

}
