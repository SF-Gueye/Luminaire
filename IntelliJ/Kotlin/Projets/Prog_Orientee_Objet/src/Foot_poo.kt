class Joueur {
    var nom : String = ""
    var poste : String = ""
    var nombreButs : Int = 0
    var nombrePasses : Int = 0
    var cartonsJaunes : Int = 0
    var cartonsRouges : Int = 0

    constructor()

    constructor(nom: String, poste: String, nombreButs: Int, nombrePasses: Int, cartonsJaunes: Int, cartonsRouges: Int) {
        this.nom = nom
        this.poste = poste
        this.nombreButs = nombreButs
        this.nombrePasses = nombrePasses
        this.cartonsJaunes = cartonsJaunes
        this.cartonsRouges = cartonsRouges
    }

    fun marquerBut() {
        nombreButs += 1
    }

    fun fairePasse() {
        nombrePasses += 1
    }

    fun recevoirCartonJaune() {
        cartonsJaunes += 1
    }

    fun recevoirCartonsRouge() {
        cartonsRouges += 1
    }

    /*fun afficherStats() {
        println(nom, poste, nombreButs, nombrePasses, cartonsJaunes, cartonsRouges)
    }*/
}