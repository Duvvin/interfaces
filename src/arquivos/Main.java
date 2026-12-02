package arquivos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import model.entities.CarRental;
import model.entities.Vehicle;
import model.services.BrazilTaxService;
import model.services.RentalService;
import model.services.TaxService;
import model.services.UsaTaxService;

public class Main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		
		try (Scanner sc = new Scanner(System.in)) {
		System.out.println("Entre com os dados do aluguel: ");
		System.out.println("Modelo do carro: ");
		String carModel = sc.nextLine();
		System.out.println("Data de retirada: ");
		LocalDateTime start = LocalDateTime.parse(sc.nextLine(), fmt);
		System.out.println("Data de retorno: ");
		LocalDateTime finish = LocalDateTime.parse(sc.nextLine(), fmt);
		
		CarRental cr = new CarRental(start, finish, new Vehicle(carModel));
		
		System.out.println("Entre com o preço por hora: ");
		double pricePerHour = sc.nextDouble();
		System.out.println("Entre com o preço por dia: ");
		double pricePerDay = sc.nextDouble();
		sc.nextLine();
		System.out.println("País de Origem: (BR) ou (US)");
		String country = sc.nextLine();
		
		TaxService taxService = switch(country) {
		case "BR" -> new BrazilTaxService();
		case "US" -> new UsaTaxService();
		default -> throw new IllegalArgumentException(
				"País sem regra de Imposto: " + country
			);
		};
		
		RentalService rentalService = new RentalService(pricePerHour, pricePerDay, taxService);
		
		rentalService.processInvoice(cr);
		
		System.out.println("FATURA: ");
		System.out.println("Pagamento basico: " + cr.getInvoice().getBasicPayment());
		System.out.println("Imposto: " + cr.getInvoice().getTax());
		System.out.println("Pagamento Total: " + cr.getInvoice().getTotalPayment());
		} catch (Error e) {
			System.out.println("Deu gambá na galinha");
	}
		
		
	}
}