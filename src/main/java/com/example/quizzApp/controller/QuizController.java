package com.example.quizzApp.controller;

import com.example.quizzApp.model.Question;
import com.example.quizzApp.model.QuestionWrapper;
import com.example.quizzApp.model.Response;
import com.example.quizzApp.service.QuizService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Quiz")
public class QuizController {
@Autowired
    QuizService quizService;
    @PostMapping("/create")
    public ResponseEntity<String> CreateQuuiz(@RequestParam String category,@RequestParam int numQ,@RequestParam String title)
    {
        return quizService.createQuiz(category, numQ, title);
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable int id )
    {
        return quizService.getQuizQuestion(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable int id, @RequestBody List<Response> response)
    {
       return  quizService.calculateresult(id,response);
    }
}
