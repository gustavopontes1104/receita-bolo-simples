public class ReceitaTeste {
    public static void main(String [] args) {
        //Criar objetos
        Receita minhaReceita = new Receita();
        minhaReceita.nomeReceita = "Bolo de Milho";
        minhaReceita.nomeAutor = "Vanessa Souza";
        minhaReceita.tempoPreparo = 50;
        minhaReceita.dificuldade = "Muito fácil";
        minhaReceita.custo = "Custo baixo";
        minhaReceita.porcoes = 10;
        minhaReceita.descricao = "Esse bolo é bom demaize é";
        minhaReceita.avaliacao = 5;
        System.out.println(minhaReceita.nomeReceita);
        System.out.println(minhaReceita.nomeAutor);
        System.out.println(minhaReceita.tempoPreparo + "min" + "\t\t" +
                minhaReceita.dificuldade + "\t\t" +
                minhaReceita.custo + "\t\t" +
                minhaReceita.porcoes + " porções");
        System.out.println(minhaReceita.descricao);
}
}
