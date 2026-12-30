<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!doctype html><html lang="en"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Student Management System</title><link rel="stylesheet" href="style.css">
<main><header><strong>KCE / STUDENT RECORDS</strong><nav><a href="students">Directory</a><a class="btn" href="add">+ Add student</a></nav></header>
<h1>Student directory</h1>
<form class="bar" action="search" role="search"><input type="search" aria-label="Search by student name or course" aria-describedby="search-help" name="q" maxlength="100" placeholder="Search by name or course" value="<c:out value='${q}'/>"><button>Search</button><c:if test="${not empty q}"><a href="search?q=">Clear search</a></c:if></form>
<p id="search-help">This browser remembers your last search for seven days. Clear the search to see all students.</p>
<c:choose>
  <c:when test="${empty rows and not empty q}">
    <section class="panel edit" role="status">
      <strong>No students match your search</strong>
      <p>Try part of a student’s name or course, or <a href="search?q=">show all students</a>.</p>
    </section>
  </c:when>
  <c:when test="${empty rows}">
    <section class="panel edit" role="status">
      <strong>No students yet</strong>
      <p><a href="add">Add the first student</a> to start the directory.</p>
    </section>
  </c:when>
  <c:otherwise>
<div class="panel"><table><tr><th>ID</th><th>Student</th><th>Course</th><th>GPA</th><th>Semester</th><th>Hometown</th><th>Actions</th></tr>
<c:forEach items="${rows}" var="s"><tr><td>${s.id}</td><td><b><c:out value="${s.name}"/></b><small><c:out value="${s.email}"/></small></td>
<td><c:out value="${s.course}"/></td><td>${s.gpa}</td><td>${s.semester}</td><td><c:out value="${s.hometown}"/></td>
<td><form class="actions" action="delete" method="post" onsubmit="return confirm('Delete student?')"><a href="update?id=${s.id}">Edit</a><button class="danger" name="id" value="${s.id}">Delete</button></form></td></tr></c:forEach></table>
</div>
  </c:otherwise>
</c:choose>
</main><jsp:useBean id="now" class="java.util.Date"/>
<footer>Navas A · 717825P134 <span>Server time · <fmt:formatDate value="${now}" pattern="dd MMM yyyy HH:mm:ss z"/></span></footer></html>
