package com.abc.springrelation.aspectExecutions;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class BankAspect {
    @Before("execution(* com.abc.springrelation.service.BankService.deposit(..))")
    public void beforeDeposit(JoinPoint jp){
        Object[] args = jp.getArgs();
        System.out.println("Validating deposit for account: " + args[0] + ", amount: " + args[1]);
    }

    @AfterReturning(value = "execution(* com.abc.springrelation.service.BankService.checkBalance(..))",
    returning = "balance")
    public void afterReturningBalance(JoinPoint jp, Object balance){
        System.out.println("Balance Check completed. Returned: " + balance);
    }

    @Around("execution(* com.abc.springrelation.service.BankService.transfer(..))")
    public Object aroundTransfer(ProceedingJoinPoint pjp) throws Throwable{
        Object[] args = pjp.getArgs();
        System.out.println("Starting Transfer process: " + args[0] + " -> " + args[1] + " amount " + args[2]);
        Object result = pjp.proceed();
        System.out.println("Transfer Completed Successful!");
        return result;
    }

    // ✅ After Throwing Advice
    @AfterThrowing(pointcut = "execution(* com.abc.springrelation.service.BankService.withdraw(..))",
            throwing = "ex")
    public void afterThrowingWithdraw(Exception ex) {
        System.out.println("⚠️ Withdrawal failed: " + ex.getMessage());
    }

    // ✅ After (Finally) Advice
    @After("execution(* com.abc.springrelation.service.BankService.withdraw(..))")
    public void afterWithdraw(JoinPoint jp) {
        System.out.println("📝 Transaction log: withdraw method finished (success or failure).");
    }

}
