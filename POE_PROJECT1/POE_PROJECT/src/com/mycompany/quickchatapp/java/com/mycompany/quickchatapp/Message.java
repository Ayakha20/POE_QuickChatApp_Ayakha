package com.mycompany.quickchatapp;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.Random;
import java.io.FileWriter;;
import java.io.IOException;

public class Message {
    
    //Static Fields
    private static int messageCounter = 0;
    private static ArrayList<Message> messageList = new ArrayList<>();
    
    //Instance fields
    private String messageID;
    private String recipient;
    private String message;
    private String messageHash;
    
    //Constructor
    public Message(String recipient, String message) {
        this.messageID = generateMessageID();
        this.recipient = recipient;
        this.message = message;
        this.messageHash = createMessageHash();
    }
    // Generate a 10-digit random message ID
    public  static String generateMessageID() {
        Random rand = new Random();
        StringBuilder id = new StringBuilder();
        for (int i = 0; i< 10; i++) {
            id.append(rand.nextInt(10));
        }
        return id.toString();
    }
    //Check Message ID length
    public boolean checkMessageID() {
        return this.messageID.length() <=10;
    }
    //Check Recipient Cell
    public boolean checkRecipientCell() {
        return recipient != null && recipient.startsWith("+") && recipient.length() ==12;
            
    }
    //Create Message Hash
    public String createMessageHash() {
        if (message == null || message.isEmpty()) {
            return "INVALID_HASH";
        }
        String firstTwo = messageID.substring(0, 2);
        String msgNum = String.valueOf(messageCounter + 1);
        String[] words = message.trim().split(" ");
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
        return firstTwo + ":" + msgNum + ":" + firstWord + lastWord;
    }
    //Check send Message
    public String sendMessage() {
        String[] options = {"Send Message", "Disregard Message", "Store Message"};
        int choice = JOptionPane.showOptionDialog(null, "Choose an option for your message:", "Send Message", JOptionPane.DEFAULT_OPTION,JOptionPane.INFORMATION_MESSAGE,null,options,options[0]);
        
        switch(choice) {
            case 0:
                messageList.add(this);
                messageCounter++;
                return "Message successfully sent.";
            case 1:
                return "Press 0 to delete message.";
            case 2:
                return "Message successfully stored.";
            default:
                return "No action taken.";
        }
    }
    // Display Message details
    public String printMessages() {
        StringBuilder output = new StringBuilder();
        for (Message msg : messageList) {
            output.append("Message ID: ").append(msg.messageID).append("\n")
                    .append("Message Hash: ").append(msg.messageHash).append("\n")
                    .append("Recipient: ").append(msg.recipient).append("\n")
                    .append("Message: ").append(msg.message).append("\n"); 
        }
        return output.toString();
    }
    // Return Total Messages sent
    public static int returnTotallMessages() {
        return messageCounter;
    }
    // Store Message 
    public void storeMessage() {
        String jsonString = "{"
                + "\"MessageID\":\"" + messageID + "\","
                        + "\"MessageHash\":\"" + messageHash + "\","
                        + "\"Recipient\":\""+ recipient + "\","
                        + "\"Message\":\"" +message + "\"}";
                        
            try (FileWriter file = new FileWriter("messages.json", true)) {
                file.write(jsonString + System.lineSeparator());
                file.flush();
            } catch (IOException e) {
                e.printStackTrace();
        }
    }
    // Getter methods
    public String getMessageID() { return messageID; }
    public String getMessage()  { return message; }
    public String getRecipient() { return recipient; }
    public String getMessageHashValue() { return messageHash; }
}

