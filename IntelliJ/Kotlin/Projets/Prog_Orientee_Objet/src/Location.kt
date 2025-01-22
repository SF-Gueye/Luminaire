/*class Location {
    var nom = ""
    var categorie = ""
    var km = 0
    var jours_location = 0

    constructor() {
    }

    constructor(nom: String, categorie: String, km: Int, jours_location: Int) {
        this.nom = nom
        this.categorie = categorie
        this.km = km
        this.jours_location = jours_location
    }


    fun montantJour(): Int {
        var prixJournalier = 0

        if (this.categorie == "E")
            prixJournalier = 30

        else if (this.categorie == "C")
            prixJournalier = 50

        else if (this.categorie == "L")
            prixJournalier = 75

        else
            montantJour()

        return prixJournalier
    }


    fun montantLocation(): Int {
        return this.montantJour() * this.jours_location
    }
    fun kmSupplementaire(): Double {
        val km = this.km - (100.0 * this.jours_location)
        return ( if(km > 0.0) km * 0.5 else 0.0)
    }

    /*fun kmSupplementaire(): Any {
        return if (this.km > 100) {
            return 100 - this.km
        } else {}
    }


    fun pxKmSupplementair() {
        return if (this.kmSupplementaire() == true) {
            return (this.kmSupplementaire() * 0.5) * this.jours_location
        } else {}
    }*/


    fun montantTotal(): Double {
        val total = this.montantJour() + this.kmSupplementaire()
        return total
    }


    override fun toString(): String {
        return "Location(nom='$nom', categorie=$categorie, km=$km, jours_location=$jours_location)"
    }
}


fun main() {
    val l1 = Location()
    println(l1)
    l1.nom = "Michel"
    l1.categorie = "E"
    l1.km = 85
    l1.jours_location = 21
    println(l1)
    println(l1.montantTotal())

    val l2 = Location("Bob", "C", 124, 12)
    println(l2)
    println(l2.montantTotal())
}
*/














class Location {
    var nom = ""
    var categorie = 'x'
    var nbKmParcourus = 0
    var nbJoursLocation = 0

    constructor()

    constructor(nom: String, categorie: Char, nbKmParcourus: Int, nbJoursLocation: Int) {
        this.nom = nom
        this.categorie = categorie
        this.nbKmParcourus = nbKmParcourus
        this.nbJoursLocation = nbJoursLocation
    }

    fun montantJour() : Int {
        var montant = 0
        if ( this.categorie == 'E')
            montant = 30
        else if ( this.categorie == 'C')
            montant = 50
        else if ( this.categorie == 'L')
            montant = 70
        return montant
    }
    fun montantLocation() = this.montantJour() * this.nbJoursLocation

    fun kmSupplementaire(): Double {
        var km = this.nbKmParcourus - (100.0 * this.nbJoursLocation)
        return ( if(km > 0.0) km * 0.5 else 0.0)
    }

    fun montantTotal(): Double = this.montantLocation() + this.kmSupplementaire()


    override fun toString(): String {
        return "Location(nom='$nom', categorie=$categorie, km=$nbKmParcourus, jours_location=$nbJoursLocation)"
    }
}

fun main() {
    val l1 = Location()
    println(l1)
    l1.nom = "Michel"
    l1.categorie = 'E'
    l1.nbKmParcourus = 85
    l1.nbJoursLocation = 21
    println(l1)
    println(l1.montantTotal())

    val l2 = Location("Bob", 'C', 124, 12)
    println(l2)
    println(l2.montantTotal())
}