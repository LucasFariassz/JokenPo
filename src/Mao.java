abstract class Jogada {
    public abstract String getNome ();
    public abstract String comparar (Jogada outra);
}

class Pedra extends Jogada {
    public String getNome() {return "Pedra"; }

    public String comparar (Jogada outra){
        if (outra instanceof Pedra) return "Empate!";
        if (outra instanceof Tesoura) return "Ganha!";
        return "Papel vence Pedra!";
    }
}

class Papel extends Jogada {
    public String getNome() { return "Papel"; }

    public String comparar(Jogada outra) {
        if (outra instanceof Papel) return "Empate!";
        if (outra instanceof Pedra) return "Ganha!";
        return "Tesoura ganha do Papel!";
    }
}

class Tesoura extends Jogada {
    public String getNome() { return "Tesoura"; }

    public String comparar (Jogada outra) {
        if (outra instanceof  Tesoura) return "Empate!";
        if (outra instanceof Papel) return "Ganha!";
        return "Pedra ganha de Tesoura!";
    }
}