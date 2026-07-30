package com.evertcode.wms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.evertcode.wms.model.InventoryItem;

/**
 * 
 * @author evertcode
 *
 */

@Repository
public interface InventoryRepository extends JpaRepository<InventoryItem, Long> {

}
