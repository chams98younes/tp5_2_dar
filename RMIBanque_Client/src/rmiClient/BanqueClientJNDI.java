package rmiClient;

import javax.naming.Context;
import javax.naming.InitialContext;

import metier.Compte;
import rmiService.IBanque;

/**
 * Étape 5 : BanqueClient avec JNDI (lookup via InitialContext,
 * configuré par jndi.properties).
 */
public class BanqueClientJNDI {
    public static void main(String[] args) {
        try {
            Context ctx = new InitialContext();
            IBanque stub = (IBanque) ctx.lookup("BanqueService");
            System.out.println(stub.creerCompte(new Compte(1, 1000)));
            System.out.println(stub.creerCompte(new Compte(1, 500)));
            System.out.println(stub.getInfoCompte(1));
            System.out.println(stub.getInfoCompte(99));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
