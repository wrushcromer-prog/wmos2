package com.evertcode.wms.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

/**
 * 
 * @author evertcode
 *
 */

@Entity
public class InventoryItem {
	@Id
    @GeneratedValue
    private Long id;
	
	@Column(name = "sku")
	private String sku;
	
	@Column(name = "description")
	private String description;

    @Column(name = "location")
    private String location;

    @Column(name = "quantity")
    private String quantity;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSku() {
		return sku;
	}

	public void setSku(String sku) {
		this.sku = sku;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	@Override
	public String toString() {
		return "InventoryItem [id=" + id + ", sku=" + sku + ", description=" + description + ", location="
				+ location + ", quantity=" + quantity + "]";
	}
	
}
