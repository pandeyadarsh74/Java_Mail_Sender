package com.otp.entity;

public class WhatsappMessage {
    private String from;
    private String text;
    private String direction; // "sent" or "received"

    public WhatsappMessage() {}

    public WhatsappMessage(String from, String text, String direction) {
        this.from = from;
        this.text = text;
        this.direction = direction;
    }

    public String getFrom() { return from; }
    public void setFrom(String from) { this.from = from; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public String getDirection() { return direction; }
    public void setDirection(String direction) { this.direction = direction; }
}
