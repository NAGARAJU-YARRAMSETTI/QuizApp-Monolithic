package com.example.quizzApp.service;

import com.example.quizzApp.dao.QuestionDao;
import com.example.quizzApp.dao.QuizDao;
import com.example.quizzApp.model.Question;
import com.example.quizzApp.model.QuestionWrapper;
import com.example.quizzApp.model.Quiz;
import com.example.quizzApp.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    QuizDao quizDao;
    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title)
    {
        List<Question> questions = questionDao.findRandomQuestionByCategory(category,numQ);
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizDao.save(quiz);
        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(int id) {
       Optional<Quiz> quiz = Optional.ofNullable(quizDao.getReferenceById(id));
       List<Question>  questionFromDb = quiz.get().getQuestions();
       List<QuestionWrapper> questionsforuser = new ArrayList<>();
      for(Question q:questionFromDb)
      {
          QuestionWrapper qw = new QuestionWrapper(q.getId(),q.getQuestiontitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
          questionsforuser.add(qw);
      }
       return new ResponseEntity<>(questionsforuser,HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateresult(int id, List<Response> responses) {

        Optional<Quiz> quiz = quizDao.findById(id);
        List<Question> questions = quiz.get().getQuestions();
        int right=0;
        int i=0;
        for(Response response:responses)
        {
            if(response.getResponse().equals(questions.get(i)))
                right++;
            i++;

        }
        return new ResponseEntity<>(right,HttpStatus.OK);
    }
}
