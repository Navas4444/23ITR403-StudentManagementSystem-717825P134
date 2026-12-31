<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!doctype html><html lang="en"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Student Management System</title><link rel="stylesheet" href="style.css">
<main><header><strong>KCE / STUDENT RECORDS</strong><nav><a href="students">Directory</a><a class="btn" href="add">+ Add student</a></nav></header>
<h1>Update student</h1><form class="panel edit" method="post" action="update">
<c:if test="${not empty error}"><p id="student-error" class="error" role="alert" tabindex="-1" autofocus>
  <c:out value="${error}"/>
  <c:if test="${not empty invalidField}"><a href="#student-${invalidField}">Go to field</a></c:if>
</p></c:if>
<label for="student-name">Student name
  <input id="student-name" required name="name"
    <c:if test="${invalidField eq 'name'}">aria-invalid="true" aria-describedby="student-error"</c:if> maxlength="100" value="<c:out value='${empty error ? s.name : param.name}'/>"></label>
<label for="student-email">Email address
  <input id="student-email" required name="email"
    <c:if test="${invalidField eq 'email'}">aria-invalid="true" aria-describedby="student-error"</c:if> type="email" maxlength="100" value="<c:out value='${empty error ? s.email : param.email}'/>"></label>
<label for="student-course">Course
  <input id="student-course" required name="course"
    <c:if test="${invalidField eq 'course'}">aria-invalid="true" aria-describedby="student-error"</c:if> maxlength="50" value="<c:out value='${empty error ? s.course : param.course}'/>"></label>
<label for="student-gpa">GPA (0–10)
  <input id="student-gpa" required name="gpa"
    <c:if test="${invalidField eq 'gpa'}">aria-invalid="true" aria-describedby="student-error"</c:if> type="number" min="0" max="10" step="any" value="<c:out value='${empty error ? s.gpa : param.gpa}'/>"></label>
<label for="student-semester">Semester (1–8)
  <input id="student-semester" required name="semester"
    <c:if test="${invalidField eq 'semester'}">aria-invalid="true" aria-describedby="student-error"</c:if> type="number" min="1" max="8" value="<c:out value='${empty error ? s.semester : param.semester}'/>"></label>
<label for="student-hometown">Hometown
  <input id="student-hometown" required name="hometown"
    <c:if test="${invalidField eq 'hometown'}">aria-invalid="true" aria-describedby="student-error"</c:if> maxlength="80" value="<c:out value='${empty error ? s.hometown : param.hometown}'/>"></label>
<input type="hidden" name="id" value="<c:out value='${param.id}'/>"><button>Save student</button> <a href="students">Cancel</a></form>
</main><jsp:useBean id="now" class="java.util.Date"/>
<footer>Navas A · 717825P134 <span>Server time · <fmt:formatDate value="${now}" pattern="dd MMM yyyy HH:mm:ss z"/></span></footer></html>
