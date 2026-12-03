package com.productcatalog.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Entity
public class Offers {
	@Column(length = 25)
	private String offerName;//No cost emi,CashBack,bank offer,partner offer
	@Id
	@GeneratedValue(generator = "offers_gen", strategy = GenerationType.AUTO)
	@SequenceGenerator(name = "offers_gen",sequenceName = "offers_seq",initialValue = 100,allocationSize = 1)
	private Integer offerId;
	private String offerDesc;  
	

}
