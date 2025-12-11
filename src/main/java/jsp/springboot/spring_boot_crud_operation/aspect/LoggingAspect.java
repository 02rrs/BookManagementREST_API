package jsp.springboot.spring_boot_crud_operation.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
//	 @Before("execution(* jsp.springboot.spring_boot_crud_operation.controller.BookController.saveBook(..))")
//	    public void log() {
//	        System.out.println("Aspect log called");
//	    }
	
//	@After("execution(* jsp.springboot.spring_boot_crud_operation.controller.BookController.*(..))")
//	public void log() {
//		System.out.println("Aspect is called");
//	}
	
//	@Around("execution(* jsp.springboot.spring_boot_crud_operation.controller.BookController.*(..))")
//	public Object log(ProceedingJoinPoint joinPoint) throws Throwable {
//		long start = System.currentTimeMillis();
//		System.out.println("Aspect is called");
//		Object result=joinPoint.proceed();
//		long end = System.currentTimeMillis();
//		 System.out.println("Time taken: " + (end - start));
//		return result;
//	}
	
	@AfterReturning(
			pointcut="execution(* jsp.springboot.spring_boot_crud_operation.service.BookService.getAllBook(..))",
			returning="result"
			)
	public void logSuccess(Object result) {
		System.out.println("getAllBook executed Sucessfully");
		System.out.println("Returned data: "+result);
	}
	
	@AfterThrowing(
			pointcut="execution(* jsp.springboot.spring_boot_crud_operation.service.BookService.getAllBook(..))",
			throwing="ex"
			)
	public void logException(Exception ex) {
		System.out.println("Exception occured "+ex.getMessage());
		
	}
}