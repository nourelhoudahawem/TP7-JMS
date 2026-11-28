package tn.fss.jms;

import org.apache.activemq.ActiveMQConnectionFactory;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.DeliveryMode;
import javax.jms.MessageProducer;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;

public class JMSProducer {

    public static void main(String[] args) throws Exception {
        String nomExpediteur = "Nour El Houda Hawem"; // à remplacer

        // 1. ConnectionFactory avec l'URL du broker (protocole TCP, adresse IP, port)
        ConnectionFactory factory = new ActiveMQConnectionFactory("tcp://localhost:61616");

        // 2. Connexion + démarrage
        Connection connection = factory.createConnection();
        connection.start();

        // 3. Session transactionnelle (true) avec AUTO_ACKNOWLEDGE
        Session session = connection.createSession(true, Session.AUTO_ACKNOWLEDGE);

        // 4. Destination de type Topic
        Topic topic = session.createTopic("TP7.TOPIC");

        // 5. Producteur non persistant
        MessageProducer producer = session.createProducer(topic);
        producer.setDeliveryMode(DeliveryMode.NON_PERSISTENT);

        // 6. Message texte
        TextMessage message = session.createTextMessage("Hello World! From: " + nomExpediteur);
        producer.send(message);

        // Session transactionnelle : il faut valider (commit) pour que le message parte
        session.commit();
        System.out.println("Message envoyé : " + message.getText());

        // 7. Fermeture
        session.close();
        connection.close();
    }
}