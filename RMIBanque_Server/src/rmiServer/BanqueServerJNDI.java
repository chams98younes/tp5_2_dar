package rmiServer;

import java.rmi.registry.LocateRegistry;

import javax.naming.Context;
import javax.naming.InitialContext;

import rmiService.BanqueImpl;

/**
 * Étape 5 : BanqueServer avec JNDI.
 * Le fichier jndi.properties (dans src) fournit java.naming.factory.initial
 * et java.naming.provider.url.
 * (Dans le dépôt, cette classe remplace le contenu de BanqueServer.)
 */
public class BanqueServerJNDI {
    public static void main(String[] args) {
        try {
            // Démarrer le registre RMI sur lequel JNDI va s'appuyer
            LocateRegistry.createRegistry(1099);
            BanqueImpl od = new BanqueImpl();
            // Contexte initial configuré par jndi.properties
            Context ctx = new InitialContext();
            ctx.rebind("BanqueService", od);
            System.out.println("Serveur banque prêt (JNDI) : " + od);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
