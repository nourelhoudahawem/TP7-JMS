package tn.fss.jms;

import org.apache.activemq.broker.BrokerService;

public class EmbededActiveMQ {

    public static void main(String[] args) throws Exception {
        // a. Objet BrokerService
        BrokerService broker = new BrokerService();

        // b. Connecteur TCP sur toutes les interfaces, port 61616
        broker.addConnector("tcp://0.0.0.0:61616");

        // Pas de stockage sur disque (messages non persistants dans ce TP)
        broker.setPersistent(false);

        // c. Démarrage
        broker.start();
        System.out.println("Broker ActiveMQ démarré sur le port 61616");

        // Garde le programme actif
        broker.waitUntilStopped();
    }
}