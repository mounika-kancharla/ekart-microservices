package com.productcatalog.dtos;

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
public class OffersDto {
	
	private String offerName;//No cost emi,CashBack,bank offer,partner offer
	private Integer offerId;
	private String offerDesc;  
	

}
