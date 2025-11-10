class Nombre {
    var nb: Int = 0

    constructor(Nb: Int) {
        this.nb = nb
    }

    constructor()

    val listeDiviseurs = mutableListOf<Int>()


    /*fun diviseurs(): List<Int>{

        for (i in 1..nb/2) {
            if (nb % i == 0) {
                listeDiviseurs.add(i)
            }
        }
        listeDiviseurs.add(nb)
        return listeDiviseurs
    }*/


    fun sommeChiffres(): Int {
        var somme = 0
        var num = nb
        while (num != 0) {
            somme += num % 10
            num /= 10
        }
        return somme
    }


    fun estAmi(nb2: Nombre): Boolean {
        return if (this.sommeChiffres() == nb2.sommeChiffres()) true else false
    }


    fun estPremier(): Boolean {
        if (this.diviseurs().size == 2) {
            return true
        }
        else {
            return false
        }
    }


    fun diviseurs(): List<Int>{
        val diviseurs = mutableListOf<Int>()
        for (i in 1..this.nb) {
            if (this.nb % i == 0) {
                diviseurs.add(i)
            }
        }
        return diviseurs
    }


    /*fun estAmi(nb2: Int): Boolean {
        var total_Nb1 = 0
        var total_Nb2 = 0

        for (i in listeDiviseurs) {
            total_Nb1 += i
        }

        val nb2 = Nombre()
        diviseurs()

        for (i in listeDiviseurs) {
            total_Nb2 += i
        }

        if (total_Nb1 == total_Nb2) {
            return true
        }
        else {
            return false
        }
    }*/


    /*fun sommeChiffres(): Int {
        var somme = Nb
        var res = 10

        while (somme != 0) {
            if (somme % res == 0) {
                res += somme / res
            }
            res = res * 10

        }
        return res
    }*/


    override fun toString(): String {
        return "Nombre : nb = $nb "
    }
}

fun main() {
    val nb1 = Nombre()
    nb1.nb = 220
    val nb2 = Nombre()
    nb2.nb = 284
    println(nb1.diviseurs())

    println(nb1.estPremier())

    println(nb1.sommeChiffres())

    println(nb1.estAmi(nb2))

}