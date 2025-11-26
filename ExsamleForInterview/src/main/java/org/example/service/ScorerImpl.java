package org.example.service;

import org.example.entity.Document;
import org.example.entity.User;

public class ScorerImpl implements Scorer<Document, User> {
    @Override
    public double getScore(Document doc, User user) {
        double sizeDoc = doc.getContent().length();
        return  sizeDoc / user.getAge();
    }
}
