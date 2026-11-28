package tn.fss.jms;

import org.apache.activemq.ActiveMQConnectionFactory;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.Message;
import javax.jms.MessageConsumer;
import javax.jms.MessageListener;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;

public class JMSConsumer {

    public static void main(String[] args) throws Exception {

        // 1. ConnectionFactory vers le broker
        ConnectionFactory factory = new ActiveMQConnectionFactory("tcp://localhost:61616");

        // 2. Connexion
        Connection connection = factory.createConnection();

        // 3. Session (non transactionnelle, AUTO_ACKNOWLEDGE)
        Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);

        // 4. Destination : même Topic que le producteur (le nom doit être identique)
        Topic topic = session.createTopic("TP7.TOPIC");

        // 5. MessageConsumer
        MessageConsumer consumer = session.createConsumer(topic);

        // 6. Listener pour la réception asynchrone
        consumer.setMessageListener(new MessageListener() {
            @Override
            public void onMessage(Message message) {
                try {
                    if (message instanceof TextMessage) {
                        TextMessage textMessage = (TextMessage) message;
                        System.out.println("Message reçu : " + textMessage.getText());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        // 7. Démarrage de la connexion : la réception commence
        connection.start();
        System.out.println("Consommateur en attente de messages sur TP7.TOPIC...");

        // Garde le programme actif pour continuer à écouter
        Thread.sleep(Long.MAX_VALUE);
    }
}