public class Main {
    public static void main(String[] args) {

        System.out.println("Este é um programa de filmes");
        System.out.println("Filme: Star Trek Discovery");

        int anoDeLancamento =1975;
        boolean incluidoNoPlano = true;
        double notaDoFilme = 10;
        double media = (10 + 9 + 9.5) /3;



        String sinopse;
        sinopse = "No meio de sua viagem de cinco anos, a tripulação da USS Enterprise é atacada por alienígenas, e a nave fica completamente destruída. Isolados num planeta desconhecido, e sem perspectiva de resgate" ;
        System.out.println(sinopse);
        System.out.println("Ano de lançamento: " + anoDeLancamento);
        System.out.println("Nota: "+media);

        int classificacao ;
        classificacao = (int)(media /2);
        System.out.println(classificacao);



    }
}