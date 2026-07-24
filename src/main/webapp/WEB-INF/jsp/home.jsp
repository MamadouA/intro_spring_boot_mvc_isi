<!-- home.jsp -->
<html>
    <body>
    <h1>${message}</h1>

    <div style="display: flex; flex-direction: column; gap: 25px; width: 700px; margin: auto;">
        <h2>Incription</h2>
            <form action="/register" method="POST" style="display: flex; flex-direction: column; gap: 25px; width: 700px; margin: auto;">
                <label>Nom</label>
                <input type="text" name="firstname" style="padding: 4px;" placeholer= "saisir votre nom"/>

                <label>Prenom</label>
                <input type="text" name="lastname" style="padding: 4px;" placeholer= "saisir votre prénom"/>

                <label>Age</label>
                <input type="number" name="age" style="padding: 4px;"/>

                <label>Sexe</label>
                <select style="padding: 4px;">
                    <option value="Masculin">Masculin</option>
                    <option value="Feminin">Féminin</option>
                </select>

                <button style="padding: 4px;">Enregistrer</button>
            </form>
    </div>
    </body>
</html>