package QuickChatApp;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


public class MessageManager {
    private List<Message> sentMessages = new ArrayList<>();
    private List<Message> disregardedMessages = new ArrayList<>();
    private List<Message> storedMessages = new ArrayList<>();

    public void addMessage(Message m) {
        switch (m.getFlag().toLowerCase()) {
            case "sent":
                sentMessages.add(m);
                break;
            case "disregard":
            case "disregarded":
                disregardedMessages.add(m);
                break;
            case "stored":
                storedMessages.add(m);
                break;
            default:
                System.out.println("Unknown flag: " + m.getFlag());
        }
    }

    public void loadStoredFromJson(String jsonFilePath) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        List<Message> list = mapper.readValue(new File(jsonFilePath),
                new TypeReference<List<Message>>() {});
        for (Message m : list) {
            storedMessages.add(m);
        }
    }

    //Display sender and recipient of all sent messages
    public void displaySenderRecipientOfSent() {
        System.out.println("Sender and Recipient of all SENT messages:");
        for (Message m : sentMessages) {
            System.out.println("Sender: " + m.getSender() + ", Recipient: " + m.getRecipient());
        }
    }

    //Display the longest sent message
    public Message getLongestSentMessage() {
        if (sentMessages.isEmpty()) {
            return null;
        }
        Message longest = sentMessages.get(0);
        for (Message m : sentMessages) {
            if (m.getContent().length() > longest.getContent().length()) {
                longest = m;
            }
        }
        return longest;
    }

    //Search for a message ID and display corresponding recipient + message content
    public Message findById(String id) {
        for (Message m : sentMessages) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        for (Message m : storedMessages) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        for (Message m : disregardedMessages) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        return null;
    }

    //Search for all messages sent to a particular recipient
    public List<Message> findByRecipient(String recipient) {
        List<Message> results = new ArrayList<>();
        for (Message m : sentMessages) {
            if (m.getRecipient().equals(recipient)) {
                results.add(m);
            }
        }
        return results;
    }

    //Delete a message using the message hash
    public boolean deleteByHash(String hash) {
        Iterator<Message> it = sentMessages.iterator();
        while (it.hasNext()) {
            if (it.next().getHash().equals(hash)) {
                it.remove();
                return true;
            }
        }
        it = storedMessages.iterator();
        while (it.hasNext()) {
            if (it.next().getHash().equals(hash)) {
                it.remove();
                return true;
            }
        }
        it = disregardedMessages.iterator();
        while (it.hasNext()) {
            if (it.next().getHash().equals(hash)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    //Display a report listing full details of all sent messages
    public void printReportOfSent() {
        System.out.println("REPORT – All Sent Messages:");
        for (Message m : sentMessages) {
            System.out.println(m);
        }
    }

    public List<Message> findByRecipientIncludingStored(String recipient) {
    List<Message> results = new ArrayList<>();

    for (Message m : sentMessages) {
        if (m.getRecipient().equals(recipient))
            results.add(m);
    }
    for (Message m : storedMessages) {
        if (m.getRecipient().equals(recipient))
            results.add(m);
    }
    return results;
}

    //Getters for arrays
    public List<Message> getSentMessages() { return sentMessages; }
    public List<Message> getDisregardedMessages() { return disregardedMessages; }
    public List<Message> getStoredMessages() { return storedMessages; }
}
