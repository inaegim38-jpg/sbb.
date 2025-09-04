package com.mysite.sbb.answer;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mysite.sbb.answer.Answer; // 이 부분이 핵심입니다.

public interface AnswerRepository extends JpaRepository<Answer, Integer> {

}