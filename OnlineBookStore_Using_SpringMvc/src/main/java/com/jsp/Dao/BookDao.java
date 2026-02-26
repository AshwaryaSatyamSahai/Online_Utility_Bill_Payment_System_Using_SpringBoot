package com.jsp.Dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jsp.Dto.Book;

@Repository
public class BookDao {

	@Autowired
	EntityManager manager;
	
	@Autowired
	EntityTransaction transaction;
	
	// to find book by id
	public Book getBookById(int id) {					
		return manager.find(Book.class, id);
	}
	
	// to find book by title
	public List<Book> getBookByTitle(String title) {
		
		return manager.createQuery("select b from Book b where b.title LIKE :title" , Book.class)
		.setParameter("title", "%"+title+"%")
		.getResultList();
	}
}













