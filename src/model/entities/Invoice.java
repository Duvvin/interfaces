package model.entities;

public class Invoice {
	private Double basicPayment;
	private Double tax;
	
	public Invoice() {
	}

	public Invoice(Double basicpayment, Double tax) {
		this.basicPayment = basicpayment;
		this.tax = tax;
	}
	
	public Double getTotalPayment() {
		return getBasicPayment() + getTax();
	}

	public Double getBasicPayment() {
		return basicPayment;
	}

	public void setBasicpayment(Double basicpayment) {
		this.basicPayment = basicpayment;
	}

	public Double getTax() {
		return tax;
	}

	public void setTax(Double tax) {
		this.tax = tax;
	}
	
	
	
}
