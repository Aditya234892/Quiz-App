package com.aditya.quizapp.service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.aditya.quizapp.dao.QuestionDao;
import com.aditya.quizapp.dao.QuizDao;
import com.aditya.quizapp.model.QuestionWrapper;
import com.aditya.quizapp.model.Questions;
import com.aditya.quizapp.model.Quiz;
import com.aditya.quizapp.model.Response;

@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;
    @Autowired
    QuestionDao questionDao;
    
    public ResponseEntity<String> createQuiz(String category, int numQ, String title){

        List<Questions> questions =  questionDao.findRandomQuestionsByCategory(category, numQ);

        Quiz quiz = new Quiz();
        quiz.setTitlel(title);
        quiz.setQuestions(questions);
        quizDao.save(quiz);

        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id){
        Optional<Quiz> quiz = quizDao.findById(id);
        List<Questions> questionsFromDB =quiz.get().getQuestions();
        List<QuestionWrapper> questionsForUser  = new ArrayList<>();

        for(Questions q : questionsFromDB){
            QuestionWrapper qw  = new QuestionWrapper(q.getId(), q.getQuestiontitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
            questionsForUser.add(qw);
        }

        return new ResponseEntity<>(questionsForUser, HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateScore(Integer id, List<Response> response){
        Optional<Quiz> quiz = quizDao.findById(id);
        List<Questions> questions = quiz.get().getQuestions();
        int correctCount = 0;
        int i = 0;
        for(Response res: response){
            if(res.getAnswer().equals(questions.get(i).getRightanswer())){
                correctCount++;
            }
            i++;
        }

        return new ResponseEntity<>(correctCount, HttpStatus.OK);
    }
    
}