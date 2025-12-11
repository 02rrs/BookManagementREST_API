package jsp.springboot.spring_boot_crud_operation.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {
	@Around("execution(* jsp.springboot.spring_boot_crud_operation.service.BookService.*(..))")
	public Object mesureTime(ProceedingJoinPoint joinPoint) throws Throwable {
		long start=System.currentTimeMillis();
		try {
			Object result=joinPoint.proceed();
			return result;
		} catch (Throwable e) {
			System.err.println("Exception in method: "+joinPoint.getSignature());
			throw e;
		} finally {
	        long end = System.currentTimeMillis();
	        System.out.println(joinPoint.getSignature() + " executed in " + (end - start) + " ms");
		}
	}
}