package com.dada.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Item 
{
	@Id
	private long itemId;
	
	@Column
	private String itemName;
	
	@Column
	private int itemPrice;
	
}
