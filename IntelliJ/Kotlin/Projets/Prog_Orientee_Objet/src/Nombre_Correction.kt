class Nombre_Correction {
    var nb: Int = 0
    /**
     * Crée un nouvel objet "Nombre" qui sera initialisé avec la valeur du paramètre
    nb
     * @param nb la valeur du nombre
     */
    constructor(nb: Int) {
        this.nb = nb
    }
    /**
     * Crée un nouvel objet "Nombre" avec une valeur par défaut à 0
     *
     */
    constructor()
    /**
     *calcul puis retourne la somme des chiffres ( en base 10) qui composent le
     *nombre
     */
    fun sommeChiffres(): Int {
        var somme = 0
        var num = nb
        while (num != 0) {
            somme += num % 10
            num /= 10
        }
        return somme
    }
    /**
    1*retourne vrai si l'objet Nombre nb2 passé en paramètre est ami
     */
    fun estAmi(nb2: Nombre_Correction): Boolean {
        return if (this.sommeChiffres() == nb2.sommeChiffres()) true else false
    }
    fun estPremier(): Boolean{
        if ( this.diviseurs().size == 2)
            return true
        else
            return false
    }
    /**
     *retourne la liste des diviseurs du nombre
     */
    fun diviseurs(): List<Int>{
        val diviseurs = mutableListOf<Int>()
        for (i in 1..this.nb) {
            if (this.nb % i == 0) {
                diviseurs.add(i)
            }
        }
        return diviseurs
    }
    /**
     *retourne true si c'est un nombre premier false dans le cas contraire
     */
    override fun toString(): String {
        return "Nombre_Corretion : nb = $nb "
    }
}

fun main() {
    val nb1 = Nombre_Correction()
    nb1.nb = 220
    println(nb1.diviseurs())

    println(nb1.estPremier())

    println(nb1.sommeChiffres())

    //println(nb1.estAmi(284))

}