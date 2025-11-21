package QuickChatApp;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

public class Message {
    private String id;
    private String sender;
    private String recipient;
    private String content;
    private String flag;
    private String hash;

    public Message(String sender, String recipient, String content, String flag) {
        this.id = UUID.randomUUID().toString();
        this.sender = sender;
        this.recipient = recipient;
        this.content = content;
        this.flag = flag;
        this.hash = computeHash(content + id);
    }

    // Default constructor needed by Jackson
    public Message() { }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getFlag() { return flag; }
    public void setFlag(String flag) { this.flag = flag; }

    public String getHash() { return hash; }
    public void setHash(String hash) { this.hash = hash; }

    private String computeHash(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            // convert bytes to hex
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("No SHA-256 algorithm", e);
        }
    }

    @Override
    public String toString() {
        return "Message{" +
            "id='" + id + '\'' +
            ", sender='" + sender + '\'' +
            ", recipient='" + recipient + '\'' +
            ", content='" + content + '\'' +
            ", flag='" + flag + '\'' +
            ", hash='" + hash + '\'' +
            '}';
    }
}
