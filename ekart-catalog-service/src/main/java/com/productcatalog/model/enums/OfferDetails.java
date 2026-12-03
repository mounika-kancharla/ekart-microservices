package com.productcatalog.model.enums;

public enum OfferDetails {

	NCI("NO COST EMI"),
	CB("CASH BACK"),
	PO("PARTNER OFFER"),
	BO("BANK OFFER");
	
	private String offerName;

	private OfferDetails(String offerName) {
		this.offerName = offerName;
	}

	public String getOfferName() {
		return offerName;
	}
	
	
}
