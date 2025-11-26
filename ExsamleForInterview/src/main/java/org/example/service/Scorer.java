package org.example.service;

public interface Scorer<Document, User> {
     double getScore(Document doc, User user);
}
