<!-- users.jsp -->
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
    <body>
    <h1>${message}</h1>

    <div style="display: flex; flex-direction: column; gap: 25px; width: 700px; margin: auto;">
        <h2>Liste des inscriptions</h2>
        <table border="1">
                <tr>
                    <th>Firstname</th>
                    <th>Lastname</th>
                    <th>Age</th>
                </tr>

                <c:forEach items="${users}" var="user">
                    <tr>
                        <td>${user.firstname}</td>
                        <td>${user.lastname}</td>
                        <td>${user.age}</td>
                    </tr>
                </c:forEach>

            </table>
        </div>
    </body>
</html>