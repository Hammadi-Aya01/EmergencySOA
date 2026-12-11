# 🚑 MyEmergency (version SOA) : centrale de gestion des urgences avec services web

Mini-projet « Architecture SOA et services web » (LSI3, FSS, 2026-2027).

Ce projet reprend l'idée de notre projet **MyEmergency** réalisé en Développement d'applications réparties (Java RMI + JNDI) et le refait en **architecture orientée services** :

- le **Gateway** (classification des urgences et envoi vers Ambulance, Pompiers ou Police) devient un **service web SOAP** (Jakarta XML Web Services + JAXB) ;
- l'**historique des urgences** est enregistré dans **MySQL** et géré par un **service REST** (JAX-RS / Jersey, CRUD complet) ;
- les données (services, mots-clés, urgences) sont aussi décrites en **XML**, validées par un **XSD** et interrogées avec **XPath** ;
- l'**interface Swing** est la même que dans la version RMI, mais elle appelle maintenant les services SOAP et REST.

![Architecture](docs/architecture.png)

## Structure du dépôt

| Dossier | Contenu |
|---|---|
| `myemergency-xml/` | `urgences.xml`, `urgences.xsd` et `MainXPath.java` (validation + requêtes XPath avec JAXP) |
| `myemergency-soap/` | Gateway SOAP : packages `model` (JAXB), `metier` (validation + classification + réponse des services), `service`, `serveur` |
| `myemergency-rest/` | Service REST (.war pour Tomcat 10) : packages `model`, `dao`, `metier`, `rest` |
| `myemergency-client/` | Interface Swing `ClientGUI` + proxy SOAP généré par wsimport (`client.generated`) + client REST |
| `database/myemergency.sql` | Création de la base MySQL et jeu de données de test |
| `docs/` | Schéma d'architecture, captures et rapport |

## Prérequis

- JDK 17
- MySQL (par exemple avec XAMPP), utilisateur `root` sans mot de passe (sinon modifier `UrgenceDAO.java`)
- Apache Tomcat 10.1
- Maven (pour compiler), SoapUI et Postman (pour les tests)

## Installation et lancement

Lancer dans cet ordre :

**1. Base de données**

```
mysql -u root < database/myemergency.sql
```

(ou phpMyAdmin > Importer > `myemergency.sql`)

**2. Gateway SOAP** (port 8686)

```
cd myemergency-soap
mvn package
java -jar target/myemergency-soap.jar
```

- WSDL : http://localhost:8686/EmergencyGateway?wsdl
- XSD généré : http://localhost:8686/EmergencyGateway?xsd=1

**3. Service REST** (Tomcat, port 8080)

```
cd myemergency-rest
mvn package
```

Copier `target/MyEmergencyREST.war` dans le dossier `webapps` de Tomcat, puis lancer `bin/startup.bat` (Windows) ou `bin/startup.sh`.

- API : http://localhost:8080/MyEmergencyREST/api/urgences

**4. Interface graphique**

```
cd myemergency-client
mvn package
java -jar target/myemergency-client.jar
```

Le proxy SOAP est déjà généré dans `src/main/java/client/generated`. Pour le régénérer (Gateway SOAP lancé) : `mvn jaxws:wsimport`.

**5. Partie XML**

```
cd myemergency-xml
java src/main/java/tn/fss/myemergency/xml/MainXPath.java
```

### Test sur deux machines

Sur la machine serveur (IP par exemple `192.168.1.10`) : `java -jar myemergency-soap.jar 192.168.1.10` et Tomcat. Sur la machine client : `java -jar myemergency-client.jar 192.168.1.10`. Le pare-feu doit autoriser les ports 8686 et 8080.

## Gateway SOAP : EmergencyGatewayWS

| Opération | Paramètres | Retour |
|---|---|---|
| `submitEmergency` | `description`, `location`, `priority` (1 à 10) | objet `emergencyResponse` : `requestId`, `serviceType` (AMBULANCE, FIRE, POLICE), `status`, `message` |
| `getServiceStatus` | `serviceType` | `ONLINE` ou `OFFLINE` |
| `getTotalRequestsHandled` | aucun | nombre d'urgences reçues |

La classification se fait par mots-clés (anglais et français) : chaque mot trouvé donne 2 points au service, le meilleur score gagne, POLICE par défaut. Le temps de traitement simulé est `priorité × 0,5 s`.

Une description ou une localisation vide, une priorité hors de 1..10 ou un service inconnu renvoient une **SOAP Fault** (`UrgenceInvalideException`).

## Service REST : /api/urgences

| Méthode | URI | Rôle | Codes |
|---|---|---|---|
| GET | `/api/urgences` | historique (les plus récentes d'abord) | 200 |
| GET | `/api/urgences?service=FIRE&statut=DISPATCHED` | filtres facultatifs | 200, 400 |
| GET | `/api/urgences/{id}` | une urgence | 200, 404 |
| POST | `/api/urgences` | enregistrer une urgence (JSON) | 201 + `Location`, 400, 409 |
| PUT | `/api/urgences/{id}` | modifier (ex. statut `TERMINEE`) | 200, 400, 404, 409 |
| DELETE | `/api/urgences/{id}` | supprimer | 204, 404 |

Exemple de corps JSON :

```json
{"reference":"EMG-1001","description":"building on fire, smoke everywhere","localisation":"Route de Tunis, Sfax","priorite":2,"service":"FIRE","statut":"DISPATCHED","message":"Fire brigade dispatched to Route de Tunis, Sfax."}
```

Les erreurs sont renvoyées en JSON : `{"erreur": "..."}`. 400 = donnée invalide, 404 = urgence absente, 409 = contrainte de la base violée (référence déjà enregistrée).

## Exemples testés

| Description | Lieu | Priorité | Service |
|---|---|---|---|
| `building on fire, smoke everywhere` | Route de Tunis, Sfax | 2 | FIRE |
| `armed robbery with a knife` | Centre ville | 3 | POLICE |
| `quelqu'un saigne, il a besoin d'un médecin` | Sakiet Ezzit | 1 | AMBULANCE |
| priorité 15 | | 15 | SOAP Fault |

## De RMI/JNDI à SOA : ce qui a changé

| Version RMI (DAR) | Version SOA (ce projet) |
|---|---|
| Interface distante `EmergencyGateway extends Remote` | Contrat `IEmergencyGatewayWS` annoté `@WebService` → WSDL |
| Registre RMI + JNDI (`rebind` / `lookup`) | `Endpoint.publish` + adresse du WSDL |
| Stub RMI obtenu par `lookup` | Proxy généré par `wsimport` à partir du WSDL |
| Objets `Serializable` (binaire Java) | Objets JAXB (XML), JSON pour REST |
| Protocole JRMP, Java uniquement | HTTP + XML/JSON, interopérable avec tout langage |
| Historique en mémoire dans l'interface | Historique dans MySQL via le service REST |
