# TP 5 – Activité 5-2 : Service de banque avec RMI et JNDI

**Matière :** Développement d'Applications Réparties – LSI 3 – FSS 2026/2027
**Étudiant :** NomPrenom

## Structure
```
RMIBanque_Server/   (metier : Compte ; rmiService : IBanque, BanqueImpl ; rmiServer : BanqueServer, BanqueServerJNDI ; src/jndi.properties)
RMIBanque_Client/   (rmiClient : BanqueClient, BanqueClientJNDI ; src/jndi.properties)
banqueClient.jar    (contient uniquement IBanque et Compte)
```

## Conception
- `metier.Compte` (Serializable) : code (int), solde (double), dateCreation (Date).
- `rmiService.IBanque` : `String creerCompte(Compte c)` et `String getInfoCompte(int code)`.
- `rmiService.BanqueImpl` : stockage dans une `HashMap<Integer, Compte>` ; la création est refusée si le code existe déjà.

## Étape 4 : version RMI Registry (`BanqueServer` / `BanqueClient`)
```
Compte 1 créé avec un solde initial de 1000.0
Erreur : le compte 1 existe déjà.
Compte [code=1, solde=1000.0, dateCreation=Fri Nov 27 15:46:41 CET 2026]
Erreur : le compte 99 n'existe pas.
```

## Étape 5 : version JNDI
`src/jndi.properties` (serveur et client) :
```
java.naming.factory.initial=com.sun.jndi.rmi.registry.RegistryContextFactory
java.naming.provider.url=rmi://localhost:1099
```
- Serveur (`BanqueServerJNDI`) : `new InitialContext().rebind("BanqueService", obj)`.
- Client (`BanqueClientJNDI`) : `new InitialContext().lookup("BanqueService")`.

Résultat client identique à l'étape 4.

> **Note :** le sujet demande de modifier `BanqueServer` et `BanqueClient` ; les versions JNDI sont fournies dans `BanqueServerJNDI` / `BanqueClientJNDI` pour garder les deux variantes. Copiez leur contenu dans `BanqueServer` / `BanqueClient` pour suivre le sujet à la lettre.

> 📷 *Insérer ici vos captures d'écran de chaque étape.*

## Synthèse
JNDI offre une API de nommage standard : le code ne dépend plus directement de `Naming` / `LocateRegistry` pour publier et chercher l'objet ; le fournisseur d'annuaire (ici le RMI Registry) est choisi par configuration dans `jndi.properties`. Le fonctionnement RMI reste inchangé.

## Ligne de commande (JNDI)
```bash
javac -d RMIBanque_Server/bin $(find RMIBanque_Server/src -name '*.java')
cp RMIBanque_Server/src/jndi.properties RMIBanque_Server/bin/
jar cf banqueClient.jar -C RMIBanque_Server/bin rmiService/IBanque.class -C RMIBanque_Server/bin metier/Compte.class
javac -cp banqueClient.jar -d RMIBanque_Client/bin $(find RMIBanque_Client/src -name '*.java')
cp RMIBanque_Client/src/jndi.properties RMIBanque_Client/bin/
java -cp RMIBanque_Server/bin rmiServer.BanqueServerJNDI                            # terminal 1
java -cp RMIBanque_Client/bin:banqueClient.jar rmiClient.BanqueClientJNDI           # terminal 2
```
(Sous Windows, remplacer `:` par `;`.)
