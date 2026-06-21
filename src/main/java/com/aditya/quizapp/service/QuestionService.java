package com.aditya.quizapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aditya.quizapp.dao.QuestionDao;
import com.aditya.quizapp.model.Questions;

@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDAO;

    public ResponseEntity<List<Questions>> getAllQuestions() {
        try{
        return new ResponseEntity<>(questionDAO.findAll(), HttpStatus.OK);
        } catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Questions>> getQuestionsByCategory(String category) {
        try{
            return new ResponseEntity<>(questionDAO.findByCategoryIgnoreCase(category), HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Questions question){
        try{
            questionDAO.save(question);
            return new ResponseEntity<>("Success", HttpStatus.CREATED);
        } catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>("Failed to add question", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<String> deleteQuestion(int id){
        try{
            questionDAO.deleteById(id);
            return new ResponseEntity<>("Success", HttpStatus.OK);
        } catch(Exception e){
            e.printStackTrace();
            return new ResponseEntity<>("Failed to delete question", HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<String> updateQuestion(Questions updatedQuestion, int id){
        try{
            Questions question = questionDAO.findById(id).orElse(null);
            if(question != null){
                question.setQuestiontitle(updatedQuestion.getQuestiontitle());
                question.setOption1(updatedQuestion.getOption1());
                question.setOption2(updatedQuestion.getOption2());
                question.setOption3(updatedQuestion.getOption3());
                question.setOption4(updatedQuestion.getOption4());
                question.setRightanswer(updatedQuestion.getRightanswer());
                question.setDifficultylevel(updatedQuestion.getDifficultylevel());
                question.setCategory(updatedQuestion.getCategory());
                questionDAO.save(question);
                return new ResponseEntity<>("Success", HttpStatus.OK);
            }
            return new ResponseEntity<>("Question not found", HttpStatus.NOT_FOUND);
        } catch(Exception e){
            e.printStackTrace();
            return new ResponseEntity<>("Failed to update question", HttpStatus.BAD_REQUEST);
        }
    }
}