package com.example.demo.Repository;

import com.example.demo.Model.Interview;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuesRepository extends JpaRepository<Interview,Long> {
}
