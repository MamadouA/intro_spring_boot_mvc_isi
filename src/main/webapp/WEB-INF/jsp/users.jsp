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

           <%
                List<User> users = (List<User>) request.getAttribute("users");

                for(User user: users) {
            %>
                <tr>
                    <td><%= user.getFirstname() %></td>
                 </tr>
            <%
                }
            %>
        </table>
        </div>
    </body>
</html>