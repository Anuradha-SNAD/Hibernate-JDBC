package org.snad;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
@Entity
public class Author {
	@Id
	int authorId;
	@NotBlank(message="Author name should not be empty")
	String authorName;
	@Email(message="Invalid Email")
	String email;
	@Min(value = 2,message="Experience should be greater than 1 year")
	int experience;
	@ManyToMany(cascade = CascadeType.PERSIST)
	@JoinTable(name = "author_book",
	joinColumns = @JoinColumn(name = "author_id"),
	inverseJoinColumns = @JoinColumn(name = "book_id") )
	List<Books> books;
	
	Author(){
		
	}
	public Author(int authorId, String authorName, String email, int experience, List<Books> books) {
		this.authorId = authorId;
		this.authorName = authorName;
		this.email = email;
		this.experience = experience;
		this.books = books;
	}

	@Override
	public String toString() {
		return "Author [authorId=" + authorId + ", authorName=" + authorName + ", email=" + email + ", experience="
				+ experience + ", books=" + books + "]";
	}
	

}
