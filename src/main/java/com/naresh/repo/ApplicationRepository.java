package com.naresh.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.naresh.model.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {


}
