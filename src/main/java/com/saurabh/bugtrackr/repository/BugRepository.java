package com.saurabh.bugtrackr.repository;

import com.saurabh.bugtrackr.model.Bug;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BugRepository extends JpaRepository<Bug, Long> {

}