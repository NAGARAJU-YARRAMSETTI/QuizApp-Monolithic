package com.example.quizzApp.controller;

import com.example.quizzApp.QuestionService;
import com.example.quizzApp.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("Question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;
    @GetMapping("/allQuestions")
    public List<Question> getquestions()
    {

        return questionService.getallquestions();
    }

    @GetMapping("/{category}")
    public ResponseEntity<List<Question>> getByCategory(@PathVariable String category)
    {

        return new ResponseEntity<>(questionService.getByCategory(category), HttpStatus.OK);
    }

    @PostMapping("/add")
    public String getByCategory(@RequestBody Question question)
    {
         return questionService.postQuestion(question);
    }
}
