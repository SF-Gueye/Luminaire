import java.time.LocalDate

class Employe {
    var matricule = {}
    var nom = ""
    var prenom = ""
    var anneeEmbauche = 0
    var salaire = 0

    constructor()

    constructor(nom: String, prenom: String, anneeEmbauche: Int, salaire: Int) {
        this.nom = nom
        this.prenom = prenom
        this.anneeEmbauche = anneeEmbauche
        this.salaire = salaire
    }

    fun anciennete(): Int {
        val anneeEnCours = LocalDate.now().year
        val anciennete = anneeEnCours - this.anneeEmbauche
        return anciennete
    }

    fun augmentationDuSalaire() {
        anciennete()
        if (anciennete() < 5) {
            this.salaire *= (1 + 0.02).toInt()
        }
        else if (anciennete() < 10) {
            this.salaire *= (1 + 0.05).toInt()
        }
        else {
            this.salaire *= (1 + 0.10).toInt()
        }
    }

    fun afficherEmploye() {
        return
    }







    override fun toString(): String {
        return "Employe(nom: ${nom.uppercase()}, prenom: ${prenom.lowercase().replaceFirstChar{it.uppercase()}}, anneeEmbauche: $anneeEmbauche, salaire: $salaire)"
    }
}
fun main() {
    val e1 = Employe()
    e1.nom = "gUeYe"
    e1.prenom = "fAnIs"
    e1.anneeEmbauche = 2020
    e1.salaire = 2000
    println(e1)

}