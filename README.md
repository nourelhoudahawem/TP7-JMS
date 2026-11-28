# TP 7 : Système distribué asynchrone : JMS avec ActiveMQ

## 4. Dépendances Maven

Les dépendances `activemq-client`, `activemq-broker` et `slf4j-simple` sont déclarées dans le `pom.xml`. Maven télécharge automatiquement les JARs.

## 5. Description des classes

### 5.1 `EmbededActiveMQ` : le broker
- Création d'un objet `BrokerService`.
- Ajout d'un connecteur TCP `tcp://0.0.0.0:61616` (écoute sur toutes les interfaces, port 61616).
- Persistance désactivée (`setPersistent(false)`), car les messages sont non persistants.
- Démarrage avec `start()`.

### 5.2 `JMSProducer` : le producteur
1. `ActiveMQConnectionFactory` avec l'URL `tcp://localhost:61616`.
2. `createConnection()` puis `start()`.
3. Session **transactionnelle** (`true`) avec `AUTO_ACKNOWLEDGE`.
4. Destination de type **Topic** (`TP7.TOPIC`).
5. `MessageProducer` en mode **NON_PERSISTENT**.
6. Envoi d'un `TextMessage` : `Hello World! From: Nour El Houda Hawem`.
7. `session.commit()` (obligatoire en session transactionnelle), puis fermeture de la session et de la connexion.

### 5.3 `JMSConsumer` : le consommateur
1. `ActiveMQConnectionFactory` avec l'URL `tcp://localhost:61616`.
2. Création de la connexion et de la session.
3. Création du même Topic (`TP7.TOPIC`).
4. Création du `MessageConsumer`.
5. Mise en place d'un **`MessageListener`** pour la réception asynchrone : la méthode `onMessage` est appelée automatiquement à chaque message.
6. Démarrage de la connexion (`connection.start()`), le programme reste actif pour écouter.

## 6. Exécution

Ordre à respecter :

1. Lancer `EmbededActiveMQ` (le broker reste actif).
2. Lancer `JMSConsumer` (il attend les messages).
3. Lancer `JMSProducer` (il envoie le message puis se termine).

> Avec un **Topic**, le consommateur doit être lancé **avant** le producteur. Sinon le message non persistant est perdu, car un abonné ne reçoit que les messages publiés après son abonnement.

## 7. Captures d'écran

### 7.1 Démarrage du broker
![Broker démarré](screenshots/1-broker.png)

### 7.2 Consommateur en attente
![Consommateur en attente](screenshots/2-consumer-attente.png)

### 7.3 Envoi du message par le producteur
![Producteur](screenshots/3-producer.png)

### 7.4 Réception du message par le consommateur
![Message reçu](screenshots/4-consumer-recu.png)

## 8. Synthèse

Ce TP m'a permis de mettre en place une communication **asynchrone** avec JMS et ActiveMQ. Le broker joue le rôle d'intermédiaire : le producteur publie un message sur un Topic sans connaître le consommateur, et le consommateur le reçoit via un listener, sans attente bloquante. Cela illustre le **découplage** entre émetteur et récepteur, caractéristique des intergiciels orientés messages.

Points importants retenus :
- Le **broker embarqué** (`BrokerService`) évite d'installer ActiveMQ séparément.
- Le modèle **Topic (publish/subscribe)** diffuse le message à tous les abonnés actifs ; un message non persistant n'est pas conservé si aucun abonné n'est connecté.
- Une session **transactionnelle** impose un `commit()` pour que le message soit réellement envoyé.
- Le **`MessageListener`** permet une réception réactive : le traitement se déclenche dès l'arrivée du message.
- ActiveMQ 5.19.x nécessite **Java 11 minimum** et utilise l'API `javax.jms`.

Difficultés rencontrées : erreur de version du JDK (SDK 8 au lieu de 11) et dépendances Maven non chargées au départ, résolues en configurant le JDK du projet et en rechargeant Maven.