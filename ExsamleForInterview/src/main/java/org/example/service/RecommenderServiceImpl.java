package org.example.service;

import lombok.extern.slf4j.Slf4j;
import org.example.entity.Document;
import org.example.entity.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
public class RecommenderServiceImpl implements RecommenderService<Document, User> {
    // допустим это БД
    List<Document> documentRepository = new ArrayList<>();

    Scorer<Document, User> scorer = new ScorerImpl();

    @Override
    public List<Document> getTop(User user, int limit) {
        if (user == null) {
            throw new IllegalArgumentException("User have value null");
        }

        if (documentRepository.isEmpty()) {
            log.info("documentRepository is empty");
            return new ArrayList<>();
        }

        // todo но это лучше переделать, потому что дикий костыль
        Map<Document, Double> result = new HashMap<>();
        List<Document> bd = documentRepository;
        bd.stream()
               .forEach(doc -> {
                   double scope = scorer.getScore(doc, user);
                   result.put(doc, scope);
               });

        List<Document> documentListTop = new ArrayList<>();

       result.entrySet().stream()
               .sorted(Map.Entry.<Document, Double>comparingByValue().reversed())
               .limit(limit)
               .forEach(entry -> {
                   documentListTop.add(entry.getKey());
               });

        log.info("Top documents {} for the user {} received", documentListTop.size(), user.getId());
        return documentListTop;
    }

    @Override
    public void addDocument(Document document) {
        documentRepository.add(document);
    }
}
