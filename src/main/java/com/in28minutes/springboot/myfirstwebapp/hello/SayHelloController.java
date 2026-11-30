package com.in28minutes.springboot.myfirstwebapp.hello;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class SayHelloController {
	//http://localhost:8080/say-hello
	@RequestMapping("say-hello")
	@ResponseBody
	public String sayHello() {
		return "Hello, what are you doing today?";
	}
	
	@RequestMapping("say-hello-html")
	@ResponseBody
	public String sayHelloHtml() {
		StringBuffer sb = new StringBuffer();
		sb.append("<html>");
		sb.append("<head>");
		sb.append("<title>Spring Boot Web App</title>");
		sb.append("</head>");
		sb.append("<body>");
		sb.append("<p><b>My first Webapp using Spring Boot</b></P");
		sb.append("</body>");
		sb.append("</html>");
		return sb.toString();
	}
	
	// "say-hello-jsp" => sayHello.jsp 
		// /src/main/resources/META-INF/resources/WEB-INF/jsp/sayHello.jsp
		// /src/main/resources/META-INF/resources/WEB-INF/jsp/welcome.jsp
		// /src/main/resources/META-INF/resources/WEB-INF/jsp/login.jsp
		// /src/main/resources/META-INF/resources/WEB-INF/jsp/todos.jsp
	@RequestMapping("say-hello-jsp")
	//@ResponseBody-returns the string we don't need that we need it to return the sayHello.jsp file
	public String sayHelloJsp() {
		return "sayHello";
	}
}
