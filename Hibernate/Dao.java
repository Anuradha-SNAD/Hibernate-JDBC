package org.snad;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Dao {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
	
	public void saveBook(Books book) {
		if(book != null) {
			et.begin();
			em.persist(book);
			et.commit();
			System.out.println("added book");
		}else {
			System.out.println("Invalid Book");
		}
	}
	public void saveAuthor(Author author) {
		if(author != null) {
			et.begin();
			em.persist(author);
			et.commit();
			System.out.println("added author");
		}else {
            System.out.println("Invalid Author");
		}
		
	}
	public void fetch(int id) {
		Author author = em.find(Author.class, id);
		if(author != null) {
			System.out.println(author);
		}else {
			System.out.println("Author Not found");
		}
	}
	public void deleteBook(int id) {
		Books book=em.find(Books.class, id);
		if(book != null) {
			et.begin();
			 for(Author author : book.author) {
		           author.books.remove(book);
		      }
			em.remove(book);
			et.commit();
			System.out.println("Book Deleted");
		}else {
			System.out.println("Book Not found");
		}
	}
	public void assignBook(int authorId,int bookId) {
		Author author = em.find(Author.class, authorId);
		Books book = em.find(Books.class, bookId);
		if(author != null && book != null) {
			et.begin();
			author.books.add(book);
			em.merge(author);
			et.commit();
			 System.out.println("Book Assigned");
		}else {
			System.out.println("Invalid IDs");
		}
	}

}
