package org.example.promptpulsemcpserver.repository;

import org.example.promptpulsemcpserver.model.Engineer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EngineerRepository extends JpaRepository<Engineer, Long> {

    Optional<Engineer> findByFullNameIgnoreCase(String fullName);
}