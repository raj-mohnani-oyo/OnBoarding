package com.raj_mohnani.demo.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import com.raj_mohnani.demo.entity.Person;
public interface PersonRepo extends JpaRepository<Person, Long> {

}
