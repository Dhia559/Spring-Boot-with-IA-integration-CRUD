package org.example.tp3.repository;

import org.example.tp3.model.Engineer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EngineerRepository extends JpaRepository<Engineer,Long > {
}
