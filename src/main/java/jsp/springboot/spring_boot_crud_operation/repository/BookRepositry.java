package jsp.springboot.spring_boot_crud_operation.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jsp.springboot.spring_boot_crud_operation.entity.Book;

public interface BookRepositry extends JpaRepository<Book, Integer>{
	public List<Book> findByAuthor(String author);
	
	public Optional<Book> findByTitleAndPublishedYear(String title,Integer year);
	
	public List<Book> findByPriceGreaterThan(Double price);
	
	public List<Book> findByPriceLessThan(Double price);
	
	public List<Book> findByPriceBetween(Double startingRange, Double endingRange);
	
	@Query("select b from Book b where b.availability = :status")
	public List<Book> getBookByAvailability(@Param("status") boolean status);
	
	@Query("select b from Book b where b.genre = :g")
	public List<Book> getBookByGenre(@Param("g") String g);

	@Query("select b from Book b where b.publishedYear=?1")
	public List<Book> getBookByYear(Integer i);
	
}