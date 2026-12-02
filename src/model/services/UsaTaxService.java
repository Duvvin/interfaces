package model.services;

public class UsaTaxService implements TaxService {

	@Override
	public Double tax(Double amount) {
		return amount * 0.10;
	}
}
