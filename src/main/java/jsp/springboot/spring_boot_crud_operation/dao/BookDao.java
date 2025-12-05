package jsp.springboot.spring_boot_crud_operation.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import jsp.springboot.spring_boot_crud_operation.dto.ResponseStructure;
import jsp.springboot.spring_boot_crud_operation.entity.Book;
import jsp.springboot.spring_boot_crud_operation.exception.IdNotFoundException;
import jsp.springboot.spring_boot_crud_operation.exception.NoRecordAvailableException;
import jsp.springboot.spring_boot_crud_operation.repository.BookRepositry;

@Repository
public class BookDao {
	
	@Autowired
	private BookRepositry bookRepository;
	
	public Book saveBook(Book book) {
		return bookRepository.save(book);
	}
	
	public List<Book> saveAll(List<Book> books){
		return bookRepository.saveAll(books);
	}
	
	public List<Book> getAllBooks(){
		return bookRepository.findAll();
	}
	
	 public Book getBookById(Integer id) {
	     Optional<Book> opt=bookRepository.findById(id);
	     
	     if(opt.isPresent()) {
	    	 return opt.get();
	     }
	     else {
	    	 throw new NoRecordAvailableException("Id not avaliable");
	     }
	 } 
	
	 public Book updateBook(Book book) {
		 return bookRepository.save(book);
	 }
	 
	 public void deleteBook(Book book) {
		bookRepository.delete(book);
	 }
	 
	 public List<Book> getBookByAuthor(String author){
		 List<Book> book=bookRepository.findByAuthor(author);
		 if(book.isEmpty()) {
			 throw new IdNotFoundException("No book find for author "+author);
		 }
		 return book;
	 }
	 
	 public Optional<Book> getBookByTitleandYear(String title,Integer year){
		 Optional<Book> opt=bookRepository.findByTitleAndPublishedYear(title, year);
		 if(opt.isEmpty()) {
			 throw new NoRecordAvailableException("No record found for given title and published year");
		 }
		 return opt;
	 }
	 
	 public List<Book> getBookByPriceGreater(Double price){
		 List<Book> books=bookRepository.findByPriceGreaterThan(price);
			
		if (books.isEmpty()) {
		     throw new NoRecordAvailableException("No books found");
		}
		return books;	
	 }
	 
	 public List<Book> getBookByPriceLess(Double price){
		 List<Book> books=bookRepository.findByPriceLessThan(price);
			
		if (books.isEmpty()) {
		     throw new NoRecordAvailableException("No books found");
		}
		return books;	
	 }
	 
	 public List<Book> getBookByPriceInBetween(Double price1,Double price2){
		 List<Book> books=bookRepository.findByPriceBetween(price1, price2);
			
		if (books.isEmpty()) {
		     throw new NoRecordAvailableException("No books found");
		}
		return books;	
	 }
	 
	 public List<Book> getBookByAvalability(Boolean bool){
		 List<Book> books=bookRepository.getBookByAvailability(bool);
			
		if (books.isEmpty()) {
		     throw new NoRecordAvailableException("No books found");
		}
		return books;	
	 }
	 
	 public List<Book> getBookByGenre(String genre){
		 List<Book> books=bookRepository.getBookByGenre(genre);
		 
		 if(books.isEmpty()) {
			 throw new NoRecordAvailableException("No book found");
		 }
		 return books;
	 }
	 
	 public List<Book> getBookByYear(Integer year){
		 List<Book> books=bookRepository.getBookByYear(year);
		 
		 if(books.isEmpty()) {
			 throw new NoRecordAvailableException("No book found");
		 }
		 return books;
	 }
	 
	 public Page<Book> getBookByPergination(int pageNumber,int pageSize){
		 Page<Book> pages= bookRepository.findAll(PageRequest.of(pageNumber, pageSize));
		 if(pages.isEmpty()) {
			 throw new NoRecordAvailableException("No book record avaliable");
		 }
		 else
			 return pages;
	 }
	 
	 public List<Book> getBookBySorting(String field){
		 return bookRepository.findAll(Sort.by(field).ascending());
	 }
	 
	 public Page<Book> getBookByPagenationAndSorting(int pageNumber,int pageSize,String field){
		 return bookRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).ascending()));
	 }
}
