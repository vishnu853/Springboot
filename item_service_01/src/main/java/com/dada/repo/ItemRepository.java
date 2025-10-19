package com.dada.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.dada.model.Item;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long>
{
	public Item findByItemName(String itemName);
	
	public Item getByItemName( String itemName);
	
	@Query(value= "select * from item where item_name=:itemName", nativeQuery = true)
	public Item viewItem(@Param("itemName") String itemName);
	
	@Query("select i from Item i where i.itemPrice = :itemPrice")
	public Item viewPriceItem(@Param("itemPrice")int itemPrice);
}
