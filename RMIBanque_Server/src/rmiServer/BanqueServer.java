package rmiServer;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

import rmiService.BanqueImpl;

/** Étape 4 : version avec le registre RMI directement (sans JNDI). */
public class BanqueServer {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            BanqueImpl od = new BanqueImpl();
            Naming.rebind("rmi://localhost:1099/BanqueService", od);
            System.out.println("Serveur banque prêt (RMI registry) : " + od);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
