package QuickChatApp;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MessageManager manager = new MessageManager();

        // 3. Populate with test data
        manager.addMessage(new Message("Unknown", "+27834557896", "Did you get the cake?", "Sent"));
        manager.addMessage(new Message("Unknown", "+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored"));
        manager.addMessage(new Message("Unknown", "+27834484567", "Yhooooo, I am at your gate.", "Disregard"));
        manager.addMessage(new Message("Developer", "0838884567", "It is dinner time!", "Sent"));
        manager.addMessage(new Message("Unknown", "+27838884567", "Ok, I am leaving without you.", "Stored"));


        //Display sender & recipient of all sent messages
        manager.displaySenderRecipientOfSent();

        //Display the longest sent message
        Message longest = manager.getLongestSentMessage();
        if (longest != null) {
            System.out.println("Longest sent message: " + longest.getContent());
        }

        //Search for a message by ID
        List<Message> sent = manager.getSentMessages();
        if (!sent.isEmpty()) {
            String idToSearch = sent.get(0).getId();
            System.out.println("Searching for message with ID: " + idToSearch);
            Message found = manager.findById(idToSearch);
            if (found != null) {
                System.out.println("Found. Recipient: " + found.getRecipient() + ", Content: " + found.getContent());
            } else {
                System.out.println("No message found with that ID.");
            }
        }

        //Search all messages to a recipient
        String recipientToSearch = "+27838884567";
        System.out.println("Messages to " + recipientToSearch + ":");
        for (Message m : manager.findByRecipient(recipientToSearch)) {
            System.out.println(m);
        }

        //Delete a message using its hash
        if (!sent.isEmpty()) {
            String hashToDelete = sent.get(0).getHash();
            boolean deleted = manager.deleteByHash(hashToDelete);
            System.out.println("Deleting message with hash " + hashToDelete + ": success = " + deleted);
        }

        //Display a report of all sent messages after deleting
        manager.printReportOfSent();
    }
}
