package org.snad;

import java.util.ArrayList;
import java.util.List;

public class Controller {
	public static void main(String[] args) {
		Books b1 = new Books(103, "HTML","Web",400);
        Books b2 = new Books(104,"CSS","Web",200);
        
        List<Books> books = new ArrayList<Books>();
        books.add(b1);
        books.add(b2);
        
        Author author = new Author(2,"Raju","Raju@gmail.com",3,books);
        
        
        Dao dao = new Dao();
//       dao.saveAuthor(author);
        dao.deleteBook(103);
//         dao.fetch(1);
//       dao.assignBook(1, 103);
		
	}

}
