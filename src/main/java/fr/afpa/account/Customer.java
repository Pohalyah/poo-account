package fr.afpa.account;

import java.util.ArrayList;

/**
 * Classe qui représente un client, propriétaire de comptes bancaires
 */
public class Customer {
    private int ID;
    private String prenom;
    private String nom;

    public Customer(int ID, String prenom, String nom) {
        this.ID = ID;
        this.prenom = prenom;
        this.nom = nom;
    }

    private ArrayList<Account> accounts = new ArrayList<Account>();

    public void addAccount(Account account) {
        if (!accounts.contains(account)) {
            accounts.add(account);
            System.out.println("Compte ajouté.");
        } else {
            System.out.println("Compte deja au client");
        }

    }

    public void removeAccount(Account account) {
        accounts.remove(account);
        System.out.println("Compte supprimé.");
    }

    public int getNumberOfAccounts() {
        return accounts.size();
    }

    public void setID(int iD) {
        ID = iD;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public int getID() {
        return ID;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    @Override
    public String toString() {

        return ID + " " + nom + " " + prenom;
    }

}
