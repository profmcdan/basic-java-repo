package com.profmcdan.demo.repository;

import com.profmcdan.demo.model.Book;
import jakarta.persistence.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
//    @Override
//    @Cacheable("")
//    Optional<Book> findById(Long id);
}
