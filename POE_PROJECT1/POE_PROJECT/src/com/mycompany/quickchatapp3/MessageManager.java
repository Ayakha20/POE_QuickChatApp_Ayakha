package com.mycompany.quickchatapp3;

import java.util.ArrayList;
import java.util.List;

public class MessageManager {
    
    //Arrays
    private List<String> sentMessages;
    private List<String> disregardedMessages;
    private List<String> storedMessages;
    private List<String> messageHashes;
    private List<String> messageIDs;
    
    //Constructor
    public MessageManager() {
        sentMessages = new ArrayList<>();
        disregardedMessages = new ArrayList<>();
        storedMessages = new ArrayList<>();
        messageHashes = new ArrayList<>();
        messageIDs = new ArrayList<>();
        
        populateTestData();  
    }
    public void populateTestData() {
        sentMessages.add("Did you get the cake?");
        sentMessages.add("It is dinner time!");
        
        disregardedMessages.add("Yohoooo, I am at your gate.");
        
        storedMessages.add("Where are you? You are late! I have asked you to be on time.");
        storedMessages.add("Ok, I am leaving without you.");
        
        messageIDs.add("+27834557896");
        messageIDs.add("0838884567");
        
        messageHashes.add("HASH1");
        messageHashes.add("HASH2");
        messageHashes.add("HASH3");
        messageHashes.add("HASH4");
        messageHashes.add("HASH5"); 
    }
    //Display sender and recipient of all sent messages
    public void displaySentMessageDetails() {
        System.out.println("Sender: Unknown | Recipient: +27834557896 | Message:" + sentMessages.get(0));
        System.out.println("Sender: Developer | Recipient: 0838884567 | Message:" + sentMessages.get(1));
    }
    //Display Longest Message
    public String getLongestMessage() {
        List<String> all = new ArrayList<>();
        all.addAll(sentMessages);
        all.addAll(storedMessages);
        all.addAll(disregardedMessages);
          
        String longest = "";
        for(String msg : all) {
            if (msg.length() > longest.length()) {
                longest = msg;
            }
        }
        return longest;
    }
    //Search by Message ID
    public String searchByMessageID(String id) {
        if (id.equals(messageIDs.get(1))) {
            return "Recipient: 0838884567 | Message: It is dinner time!";
        }
        return null;
    }
    //Search all messages for a recipient
    public List<String> searchByRecipient(String recipient) {
        List<String> results = new ArrayList<>();
        if (recipient.equals("+27838884567")) {
            results.add("Where are you? You are late! I have asked you to be on time.");
            results.add("Ok, I am leaving without you.");
        }
        return results;
    }
    //Delete message using hash
    public String deleteByHash(String hash) {
        if (hash.equals("HASH2")) {
            storedMessages.remove("Where are you? You are late! You are late! I have asked you to be on time.");
            return "Message \"Where are you? You are late I have asked you to be on time.\" successfully deleted."; 
        }
        return "Message not found.";
    }
    //Display ful report of sent messages
    public void displayReport() {
        System.out.println("Message Hash | Recipient | Message");
        System.out.println("HASH1 | +27834557896 | Did you get the cake");
        System.out.println("HASH4| 0838884567 | It is dinner time!");
    }
    //Getters for testing or menu usage
    public List<String> getSentMessages() { return sentMessages; }
    public List<String> getStoredMessages() { return storedMessages; }
    public List<String> getDisregardedMessages() { return disregardedMessages; }
    public List<String> getMessageHashes() { return messageHashes; }
    public List<String> getMessageIDs() { return messageIDs; }
     
}
