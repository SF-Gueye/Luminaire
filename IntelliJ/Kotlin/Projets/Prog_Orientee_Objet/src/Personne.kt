class Personne {
    var nom = ""
    var taille = 0.0
    var poids = 0


    constructor() {
    }

    constructor(nom: String, taille: Double, poids: Int) {
        this.nom = nom
        this.taille = taille
        this.poids = poids
    }


    fun imc(): Double {
        return this.poids / (this.taille * this.taille)
    }

    fun significationImc(): String {
        var signification = ""


        if (this.imc() < 18.5) {
            signification = "Maigreur"
        }
        else if ( this.imc() < 24.9){
            signification = "normal"
        }
        else if (this.imc() < 29.9){
            signification = "surpoids"
        }
        else {
            signification = "obésité"
        }
        return signification
    }


    override fun toString(): String {
        return "Personne(nom='$nom', taille=$taille, poids=$poids)"
    }
}

fun main() {
    val p1 = Personne()
    println(p1)
    p1.nom = "Michel"
    p1.taille = 1.7
    p1.poids = 70
    println(p1)
    println(p1.imc())
    println(p1.significationImc())

    val p2 = Personne("Bob", 1.75,80)
    println(p2)
    println(p2.imc())
    println(p2.significationImc())
}
