package org.snad;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Books {
	@Id
	int bookId;
	String bookName;
	 @NotBlank(message="Category should not be null")
	String category;
	 @Min(value = 101,message="Price should be greater than 100")
	int price;
	
	@ManyToMany(mappedBy = "books")
	List<Author> author;
	
	public Books(int bookId, String bookName, String category, int price) {
		this.bookId = bookId;
		this.bookName = bookName;
		this.category = category;
		this.price = price;
	}

	Books(){
		
	}

	@Override
	public String toString() {
		return "Books [bookId=" + bookId + ", bookName=" + bookName + ", category=" + category + ", price=" + price
				+ "]";
	}
	

}
