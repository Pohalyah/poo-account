package fr.afpa.account;

/**
 * Classe principale du projet, contient la fonction "main"
 */
class AccountMain {
	public static void main(String[] args) {
		System.out.println("\n----- Exercice de programmation objet - classes \"Account\" & \"Customer\" -----");

		// TODO instancier des objets de la classe "Account"

		Account acc1 = new Account(147, 35, "FR1420041010050500013M02606");
		Account acc2 = new Account(16, 0, "FR76 3000 4028 3798 7654 3210 944");
		Account acc3 = new Account(1337, 200, "FR76 3000 4028 3798 7654 3210 945");
		Account acc4 = new Account(13246413, 50000, "FR76 3000 4028 3798 7654 3210 94");
		Account acc5 = new Account(568, 50, "FR76 3000 4028 3798 7654 3210 947");
		Customer cust1 = new Customer(150, "Jerome", "Jeromus");
		Customer cust2 = new Customer(151, "Ludobic", "Bic");
		Customer cust3 = new Customer(152, "Maximus", "Mus");
		cust1.addAccount(acc1);
		cust2.addAccount(acc2);
		cust3.addAccount(acc3);
		cust3.addAccount(acc4);
		cust3.addAccount(acc5);

		System.out.println(cust1.getNumberOfAccounts());
		System.out.println(cust2.getNumberOfAccounts());
		System.out.println(cust3.getNumberOfAccounts());

		cust3.removeAccount(acc4);
		cust2.addAccount(acc4);
		cust1.addAccount(acc4);

		System.out.println(cust1.getNumberOfAccounts());
		System.out.println(cust2.getNumberOfAccounts());
		System.out.println(cust3.getNumberOfAccounts());

		// boolean isCorrectIban = Account.checkIban("FR1420041010050500013M02606");
		// System.out.println(isCorrectIban);
		// System.out.println("Compte1: " + acc1.getBalance());
		// System.out.println("Compte2: " + acc2.getBalance());
		// acc1.removeMoney(35);
		// System.out.println("Compte1: " + acc1.getBalance());
		// System.out.println("Compte2: " + acc2.getBalance());
		// acc1.addMoney(1500);
		// System.out.println("Compte1: " + acc1.getBalance());
		// System.out.println("Compte2: " + acc2.getBalance());
		// acc1.transfer(acc2, 1000);
		// System.out.println("Compte1: " + acc1.getBalance());
		// System.out.println("Compte2: " + acc2.getBalance());
		// TODO instancier des objets de la classe "Customer"

		// TODO ajouter un ou plusieurs objet de "Account" à des "Customer"

		// TODO afficher les informations des employés avec System.out.println
	}
}
