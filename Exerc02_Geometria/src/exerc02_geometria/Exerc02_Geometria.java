package exerc02_geometria;

import dimensao.bidimensional.TrianguloRetangulo;

public class Exerc02_Geometria {

    public static void main(String[] args) {
        TrianguloRetangulo tr1 = new TrianguloRetangulo();
        
        // TODO 4: Comentário sobre acesso direto
        // RESPOSTA: Acesso direto quebra o princípio do encapsulamento. Ao acessar atributos diretamente,
        // perdemos o controle sobre os dados do objeto. Isso significa que qualquer valor,
        // inclusive valores inválidos (como um comprimento negativo), pode ser inserido,
        // corrompendo o estado do objeto. Também torna o código mais difícil de manter,
        // pois qualquer mudança na lógica do atributo precisa ser replicada em todos os
        // lugares onde ele é acessado diretamente.
        
        // TODO 5 a 8: Atribuindo valores via setters
        tr1.setCateto1(14.5);
        tr1.setCateto2(48.1);
        tr1.setHipotenusa(51.2);
        tr1.setAlturaHipotenusa(12.3);
        
        // TODO 9: Comentário sobre o sucesso das atribuições
        // RESPOSTA: Sim, deram certo. Porque os métodos "setters" (setCateto1, etc.) na classe
        // TrianguloRetangulo foram declarados como "public". Isso os torna "portas de acesso"
        // visíveis e utilizáveis a partir de qualquer outro pacote.

        // TODO 10 a 12: Calculando e imprimindo a área
        double areaTr1 = tr1.calcularArea();
        System.out.println("Área do triângulo tr1: " + areaTr1);

        // TODO 13 e 14: Comentário sobre o possível erro de acesso à área
        // RESPOSTA: O erro não acontece porque já tornamos o método "calcularArea()" público no
        // exercício anterior, que é a solução correta para torná-lo acessível.
        
        // TODO 16 a 18: Calculando e imprimindo o perímetro
        double perimetroTr1 = tr1.calcularPerimetro();
        System.out.println("Perímetro do triângulo tr1: " + perimetroTr1);

        // TODO 19 e 20: Comentário sobre o possível erro de acesso ao perímetro
        // RESPOSTA: O erro não acontece pelo mesmo motivo: o método "calcularPerimetro()" já é público.
        
        // TODO 21 a 23: Testando com dados inválidos
        TrianguloRetangulo tr2 = new TrianguloRetangulo(-10, -8, -12.8, -6.25);
        double areaTr2 = tr2.calcularArea();
        double perimetroTr2 = tr2.calcularPerimetro();
        System.out.println("\n--- Triângulo com valores inválidos ---");
        System.out.println("Área do triângulo tr2: " + areaTr2);
        System.out.println("Perímetro do triângulo tr2: " + perimetroTr2);
        
        // TODO 24: Comentário sobre o problema de dados inválidos e a solução
        // RESPOSTA: O que acontece é que o programa executa sem erros, mas produz resultados
        // sem sentido (uma área positiva e um perímetro negativo).
        // A SOLUÇÃO é adicionar VALIDAÇÃO dentro da classe TrianguloRetangulo (nos construtores
        // e setters) para garantir que apenas valores positivos sejam aceitos, protegendo
        // a integridade do objeto.
    }
}