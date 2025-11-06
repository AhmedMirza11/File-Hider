package service;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

public class SendOTPService {
    public static void sendOTP(String email, String genOTP) {
        // Recipient email
        String to = email;

        // Sender email
        String from = "brainhacker192@gmail.com";

        // Gmail SMTP server
        String host = "smtp.gmail.com";

        // Setup mail server properties
        Properties properties = System.getProperties();
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true"); // ✅ Use TLS, not SSL
        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", "587");

        // Create session
        Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                // Use Gmail App Password here (not normal password)
                return new PasswordAuthentication(from, "cssg lyvf rblp kolw");
            }
        });

        session.setDebug(true); // enable debug for logs

        try {
            // Create a message
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
            message.setSubject("File Enc ka OTP");
            message.setText("Your One Time Password for File Enc app is: " + genOTP);

            System.out.println("sending...");
            Transport.send(message);
            System.out.println("Sent message successfully....");

        } catch (MessagingException mex) {
            mex.printStackTrace();
        }
    }
}
