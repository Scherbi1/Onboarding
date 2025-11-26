package org.example.service;

import org.example.entity.Document;
import org.example.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.example.entity.TypeDocument.PDF;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class RecommenderServiceImplTest {


    @InjectMocks
    RecommenderServiceImpl recommenderService;

    Document document;
    Document document1;
    Document document2;
    Document document3;

    List<Document> result = new ArrayList<>();
    Map<Document, Double> documentDoubleMap = new HashMap<>();

    @BeforeEach
    void setUp(){
        document = new Document(1L, PDF, "wqerqwerqwerqwerqwerqwerqwre");
        document1 = new Document(2L, PDF, "privet");
        document2 = new Document(3L, PDF, "hel");
        document3 = new Document(4L, PDF, "I am from England");
    }

    @Test
    public void getTop_UserHaveNull_returnThrow() {
        User user = null;
        int limit = 10;

        assertThrows(IllegalArgumentException.class, () -> recommenderService.getTop(user, limit));
    }

    @Test
    public void getTop_RepositoryIsEmpty_ListEmpty() {
        User user = new User();
        user.setId(1L);
        user.setAge(1);
        user.setName("iLya");

        int limit = 10;

        List<Document> result = recommenderService.getTop(user, limit);

        assertEquals(result.size(), 0);
    }

    @Test
    public void getTop_successFull_itsOk() {
        User user = new User(1L, "iLya", 1);
        int limit = 2;
        recommenderService.documentRepository.add(document);
        recommenderService.documentRepository.add(document1);
        recommenderService.documentRepository.add(document2);
        recommenderService.documentRepository.add(document3);

        List<Document> documentList = recommenderService.getTop(user, limit);

        assertEquals(documentList.size(), limit);
        assertEquals(documentList.get(0).getContent(), "wqerqwerqwerqwerqwerqwerqwre" );
        assertEquals(documentList.get(1).getContent(), "I am from England" );

    }
}
