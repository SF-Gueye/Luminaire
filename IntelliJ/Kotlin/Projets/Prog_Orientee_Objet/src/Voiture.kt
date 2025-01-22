class Voiture {
    var marque: String = ""
    var modele: String = ""
    var vitesse: Int = 0



    constructor(marque: String, modele: String, vitesse: Int) {
        this.marque = marque
        this.modele = modele
        this.vitesse = vitesse
    }

    constructor()


    fun accelerer(vitesse: Int) {
        this.vitesse += vitesse
    }

    fun ralentir(vitesse: Int) {
        this.vitesse -= vitesse
    }

    fun retourneVitesse() : String{
        return "La vitesse actuelle est de ${this.vitesse}"
    }

    override fun toString(): String {
        return "Voiture(marque='$marque', modele='$modele', vitesse='$vitesse')"
    }
}

fun main() {
    // 1)
    var v1 = Voiture()
    println(v1)
    v1.marque = "Peugeot"
    v1.modele = "308"
    v1.accelerer(60)
    println(v1.retourneVitesse())
    println(v1)

    // 2)
    var v2 = Voiture("volvo","v50",0)
    v2.accelerer(10)
    println(v2.modele)
    println(v2.retourneVitesse())
    println(v2)

    //3)
    var v3 = Voiture("Ferrari","testa rosa",200)
    println(v3)


}
