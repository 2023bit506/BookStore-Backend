package com.shubhamdev.bookstore.Dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubhamdev.bookstore.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long>{

}
