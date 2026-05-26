package com.dinesh.LearnSpring;



import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
	
	private final Calculator calculator;
	


public HomeController (Calculator calculator) {
		this.calculator= calculator;
	}

// @RequestMapping("/")
   @RequestMapping( value={"/","/home"},method=RequestMethod.GET)
    public String home() {
        return "Hello Dinesh Spring Boot Working!";
    }
   
   @GetMapping("/test")
   public String home2()
   {
	   return " print statement2";
   }
    
   @GetMapping("/sum")
   public int sum(@RequestParam("a")int a,@RequestParam("b")int b) {
		/*
		 * int sum=a+b; return sum;
		 */
	   return calculator.CalculateSum(a, b);
   }
     
   
}