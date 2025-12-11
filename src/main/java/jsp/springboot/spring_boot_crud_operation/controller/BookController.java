package jsp.springboot.spring_boot_crud_operation.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jsp.springboot.spring_boot_crud_operation.dto.ResponseStructure;
import jsp.springboot.spring_boot_crud_operation.entity.Book;
import jsp.springboot.spring_boot_crud_operation.exception.IdNotFoundException;
import jsp.springboot.spring_boot_crud_operation.exception.NoRecordAvailableException;
import jsp.springboot.spring_boot_crud_operation.repository.BookRepositry;
import jsp.springboot.spring_boot_crud_operation.service.BookService;

@RestController
@RequestMapping("/book")
public class BookController {
	@Autowired
	private BookRepositry bookRepositry;
	
	@Autowired
	private BookService bookService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Book>> saveBook(@RequestBody Book book) {
		return bookService.saveBook(book);
	}
	
	@PostMapping("/all")
	public ResponseEntity<ResponseStructure<List<Book>>> saveBook(@RequestBody List<Book> books) {
		return bookService.saveBook(books);
	}
	
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Book>>> getAllBook(){
		System.out.println("Book result fetched");
		return bookService.getAllBook();
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Book>> getBookById(@PathVariable Integer id) {
		return bookService.getBookById(id);
		
	}
	
	
	@PutMapping("{id}")
	public ResponseEntity<ResponseStructure<Book>> updateBook(@PathVariable Integer id,@RequestBody Book book) {
		book.setId(id); 
		return bookService.updateBook(book);
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteBook(@PathVariable Integer id) {
		return bookService.deleteBookById(id);
	}
	
	
	@GetMapping("/author/{author}")
	public ResponseEntity<ResponseStructure<List<Book>>> getByauthor(@PathVariable String author){
		return bookService.getBookByAuthor(author);
	}
	
	@GetMapping("/title/{title}/{year}")
	public ResponseEntity<ResponseStructure<Optional<Book>>> getBytitleAndYear(@PathVariable String title, @PathVariable Integer year){
		return bookService.getBookByTitleandYear(title, year);
	}
	
	@GetMapping("/pricegreater/{price}")
	public ResponseEntity<ResponseStructure<List<Book>>> getByPriceGreater(@PathVariable Double price){
		return bookService.getBookByPriceGreater(price);
	}
	
	@GetMapping("/priceless/{price}")
	public ResponseEntity<ResponseStructure<List<Book>>> getByPriceless(@PathVariable Double price){
		return bookService.getBookByPriceLess(price);
	}
	
	
	@GetMapping("/price/{price1}/{price2}")
	public ResponseEntity<ResponseStructure<List<Book>>> getPriceInBetween(@PathVariable Double price1,@PathVariable Double price2){
		return bookService.getBookByPriceInBetween(price1, price2);
	}
	
	
	@GetMapping("/availability/{status}")
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByAvalability(@PathVariable boolean status){
		return bookService.getBookByAvalability(status);
	}
	
	
	@GetMapping("/genre/{g}")
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByGenre(@PathVariable String g){
		return bookService.getBookByGenere(g);
	}
	
	
	@GetMapping("/publishedYear/{i}")
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByYear(@PathVariable Integer i){
		return bookService.getBookByYear(i);
	}
	
	
	@GetMapping("/pagination/{pageNumber}/{pageSize}")
	public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPagination(@PathVariable int pageNumber,@PathVariable int pageSize){
		return bookService.getBookByPergination(pageNumber, pageSize);
	}
	
	@GetMapping("/sort/{field}")
	public ResponseEntity<ResponseStructure<List<Book>>> getBookBySorting(@PathVariable String field){
		return bookService.getBookBySorting(field);
	}
	
	@GetMapping("/pagination/sort/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPagenationAndSorting(@PathVariable int pageNumber, @PathVariable int pageSize, @PathVariable String field){
		return bookService.getBookByPerginationAndSorting(pageNumber, pageSize, field);
	}
}