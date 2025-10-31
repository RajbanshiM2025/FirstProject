<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core"  prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.4.1/dist/css/bootstrap.min.css" integrity="sha384-Vkoo8x4CGsO3+Hhxv8T/Q5PaXtkKtu6ug5TOeNV6gBiFeWPGFN9MuhOf23Q9Ifjh" crossorigin="anonymous">
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h1>User Details</h1>
<input type="text" id="search" name="search">
<c:if test="${not empty action}">

<table>
  <thead>
    <tr>
    <th>Id</th>
    <th>Name</th>
    <th>Contact</th>
    <th>Salary</th>
    <th>Image</th>
    <th>Action</th>  
      </tr>
  </thead>
  
  <tbody id="th-body">
  <c:forEach items = "${action}" var= "data">
  <tr>
  <td>${data.id}</td>
  <td>${data.name}</td>
  <td>${data.contact}</td>
  <td>${data.salary}</td>
  <td><img src="${pageContext.request.contextPath}/Images/${data.file_path}" width="120" height="100" alt="Image"></td>
 <td><a href="deleteUpdate?id=${data.id}&actions=delete" onclick = "return askDelete()">Delete</a></td>
  <td><a href="deleteUpdate?id=${data.id}&actions=update" >Update</a></td>
 
  </tr>
  </c:forEach> 
  </tbody>
</table>
</c:if>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script>
    function askForDelete() {
        return confirm("Do you want to delete or not?");
    }

  
    $('#search').on('keyup', function() {
        const name = $(this).val().trim();
       
        search(name);
    });

    function search(name) {
        $.ajax({
            type: 'GET',
            url: 'Search',
            data: { name: name },
            dataType: 'json',
            success: function(response) {
                $('#th-body').empty(); 
                $.each(response, function(index, user) {
                    var row = '<tr>' +
                        '<td>' + user.id + '</td>' +
                        '<td>' + user.name + '</td>' +
                        '<td>' + user.contact + '</td>' +
                        '<td>' + user.salary + '</td>' +
                        '<td><img src="${pageContext.request.contextPath}/Images/' + user.file_path + '" alt="' + user.name + 
                        '" width="100" height="100" style="object-fit:cover; border-radius:10px;"></td>' +
                        '<td>' +
                        '<a  href="deleteUpdate?id=' + user.id + '&actions=delete" onclick="return confirm(\'Are you sure?\')">Delete</a> ' +
                        '<a  href="deleteUpdate?id=' + user.id + '&actions=update">Update</a>' +
                        '</td>' +
                        '</tr>';
                    $('#th-body').append(row);
                });
            },
            error: function(xhr, status, error) {
                console.log("Error:", error);
            }
        });
    }
</script>

</body>
</html>