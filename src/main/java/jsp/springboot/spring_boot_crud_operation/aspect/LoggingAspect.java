package jsp.springboot.spring_boot_crud_operation.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
	 @Before("execution(* jsp.springboot.spring_boot_crud_operation.controller.BookController.saveBook(..))")
	    public void log() {
	        System.out.println("Aspect log called");
	    }
}
