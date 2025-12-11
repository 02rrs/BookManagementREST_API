package jsp.springboot.spring_boot_crud_operation.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jsp.springboot.spring_boot_crud_operation.dao.BookDao;
import jsp.springboot.spring_boot_crud_operation.dto.ResponseStructure;
import jsp.springboot.spring_boot_crud_operation.entity.Book;
import jsp.springboot.spring_boot_crud_operation.exception.IdNotFoundException;
@Service
public class BookService {

	@Autowired
	private BookDao bookDao;
	
	public ResponseEntity<ResponseStructure<Book>> saveBook(Book book){
		ResponseStructure<Book> response=new ResponseStructure<Book>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Book Data Added Successfully");
		response.setData(bookDao.saveBook(book));
		System.out.println("Book data Added");
		
		return new ResponseEntity<ResponseStructure<Book>>(response, HttpStatus.CREATED);
		
	}
	
	public ResponseEntity<ResponseStructure<List<Book>>> saveBook(List<Book> books){
		ResponseStructure <List<Book>> response=new ResponseStructure<>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("All the book data Saved");
		response.setData(bookDao.saveAll(books));
		
		return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.CREATED);
	}
	
	@Transactional
	public ResponseEntity<ResponseStructure<List<Book>>> getAllBook(){
		ResponseStructure<List<Book>> response=new ResponseStructure<List<Book>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Information about all the books recived");
		response.setData(bookDao.getAllBooks());
		return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Book>> getBookById(Integer id){
		ResponseStructure<Book> response=new ResponseStructure<Book>();
		
		response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Book data for ID " + id + " retrieved successfully");
        response.setData(bookDao.getBookById(id));
        return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Book>> updateBook(Book book){
		ResponseStructure<Book> response = new ResponseStructure<>();

		if (book.getId() == null) {
			  throw new IdNotFoundException("ID must be passed");
		}

		bookDao.getBookById(book.getId());

		Book updatedBook = bookDao.updateBook(book);

		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Book updated successfully");
		response.setData(updatedBook);

		return new ResponseEntity<>(response, HttpStatus.OK);
		
	}
	
	public ResponseEntity<ResponseStructure<String>> deleteBookById(Integer id){
		Book existingBook = bookDao.getBookById(id);

	    bookDao.deleteBook(existingBook);

	    ResponseStructure<String> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Book deleted successfully");
	    response.setData("Success");

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByAuthor(String author){
		ResponseStructure<List<Book>> response=new ResponseStructure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Books fetched successfully for author: " + author);
		response.setData(bookDao.getBookByAuthor(author));

		return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
		
	}
	
	public ResponseEntity<ResponseStructure<Optional<Book>>> getBookByTitleandYear(String title,Integer year){
		ResponseStructure<Optional<Book>> response=new ResponseStructure<>();
		response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Books fetched successfully based on title and year");
	    response.setData(bookDao.getBookByTitleandYear(title, year));

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByPriceGreater(Double price){
		ResponseStructure<List<Book>> response=new ResponseStructure<List<Book>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Books fetched successfully");
		response.setData(bookDao.getBookByPriceGreater(price));

		return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByPriceLess(Double price){
		ResponseStructure<List<Book>> response=new ResponseStructure<List<Book>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Books fetched successfully");
		response.setData(bookDao.getBookByPriceLess(price));

		return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByPriceInBetween(Double price1,Double price2){
		ResponseStructure<List<Book>> response=new ResponseStructure<List<Book>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Books fetched successfully");
		response.setData(bookDao.getBookByPriceInBetween(price1, price2));

		return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByAvalability(boolean bool){
		ResponseStructure<List<Book>> response=new ResponseStructure<List<Book>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Books fetched successfully");
		response.setData(bookDao.getBookByAvalability(bool));

		return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByGenere(String genere){
		ResponseStructure<List<Book>> response=new ResponseStructure<List<Book>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Books fetched successfully");
		response.setData(bookDao.getBookByGenre(genere));

		return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByYear(Integer year){
		ResponseStructure<List<Book>> response=new ResponseStructure<List<Book>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Books fetched successfully");
		response.setData(bookDao.getBookByYear(year));

		return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPergination(int pageNumber,int pageSize){
		ResponseStructure<Page<Book>> response=new ResponseStructure<Page<Book>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Books fetched successfully");
		response.setData(bookDao.getBookByPergination(pageNumber, pageSize));

		return new ResponseEntity<ResponseStructure<Page<Book>>>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Book>>> getBookBySorting(String filed){
		ResponseStructure<List<Book>> response=new ResponseStructure<List<Book>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Books fetched successfully");
		response.setData(bookDao.getBookBySorting(filed));

		return new ResponseEntity<ResponseStructure<List<Book>>>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPerginationAndSorting(int pageNumber,int pageSize,String field){
		ResponseStructure<Page<Book>> response=new ResponseStructure<Page<Book>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Books fetched successfully");
		response.setData(bookDao.getBookByPagenationAndSorting(pageNumber, pageSize, field));;

		return new ResponseEntity<ResponseStructure<Page<Book>>>(response, HttpStatus.OK);
	}
}