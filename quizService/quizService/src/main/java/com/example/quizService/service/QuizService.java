package com.example.quizService.service;

import com.example.quizService.dao.QuizDao;
import com.example.quizService.dto.QuizDto;
import com.example.quizService.feign.QuizInterface;
import com.example.quizService.model.Question;
import com.example.quizService.model.QuestionWrapper;
import com.example.quizService.model.Quiz;
import com.example.quizService.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService  {

    @Autowired
    QuizDao quizDao;

    @Autowired
    QuizInterface quizInterface;

    public ResponseEntity<String> createQuiz(String category,int numQ,String title){
        List<Integer> questions = quizInterface.getQuestionsForQuiz(category,numQ).getBody();
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionsIds(questions);

        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
         Optional<Quiz>quiz = quizDao.findById(id);
           List<Integer>questionIds = quiz.get().getQuestionsIds();
           ResponseEntity<List<QuestionWrapper>>questionsForUser = quizInterface.getQuestionsFromId(questionIds);

           return questionsForUser;
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {

       ResponseEntity<Integer>score= quizInterface.getScore(responses);

        return score;
    }
}
