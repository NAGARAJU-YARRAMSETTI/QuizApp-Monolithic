package com.example.quizzApp;

import com.example.quizzApp.dao.QuestionDao;
import com.example.quizzApp.model.Question;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class QuestionService {
@Autowired
private QuestionDao questionDao;
    public List<Question> getallquestions()
    {
        return questionDao.findAll();
    }

    public List<Question> getByCategory(String category)
    {
        return questionDao.findBycategory(category);
    }

    public String postQuestion(Question question) {
         questionDao.save(question);
         return "success";
    }
}
