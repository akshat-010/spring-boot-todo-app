<%-- sayHello.jsp file should be in =>learn-spring-boot/src/main/resources/META-INF/resources/WEB-INF/jsp --%>

<%@ include file="common/header.jspf" %>
<%@ include file="common/navigation.jspf" %>
<div class="container">
	<h1>Welcome ${name}</h1>
	<%-- here ${name} is the variable "name" in the model.put --%>
	<a href="list-todos">Manage</a> Your Todos
</div>
<%@ include file="common/footer.jspf" %>