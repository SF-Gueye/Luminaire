class Compte {
    var solde = 0

    constructor()

    constructor(solde: Int) {
        this.solde = solde
    }

    fun getBalance(): Int { return this.solde}

    fun deposer(montant: Int) {
        this.solde += montant
    }

    fun retirer(montant: Int) {
        this.solde -= montant
    }

    fun ajouterInteret(){
        this.solde = (this.solde * (1 + 0.035)).toInt()
    }


    override fun toString(): String {
        return "Compte(solde='$solde')"
    }

}

fun main() {
    println()

    val c1 = Compte()
    c1.solde = 6666
    println(c1)
    println(c1.getBalance())
    c1.deposer(3334)
    println(c1.getBalance())
    c1.retirer(5000)
    println(c1)
    c1.ajouterInteret()
    println(c1)

    println()

    val c2 = Compte(2000)
    println(c2)
    println(c2.getBalance())
    c2.ajouterInteret()
    println(c2)

}