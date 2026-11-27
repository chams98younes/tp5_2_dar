package rmiClient;

import java.rmi.Naming;

import metier.Compte;
import rmiService.IBanque;

/** Étape 3/4 : client avec Naming.lookup (sans JNDI). */
public class BanqueClient {
    public static void main(String[] args) {
        try {
            IBanque stub = (IBanque) Naming.lookup("rmi://localhost:1099/BanqueService");
            System.out.println(stub.creerCompte(new Compte(1, 1000)));
            System.out.println(stub.creerCompte(new Compte(1, 500)));   // code déjà existant
            System.out.println(stub.getInfoCompte(1));
            System.out.println(stub.getInfoCompte(99));                  // code inexistant
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
