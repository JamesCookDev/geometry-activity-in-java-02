package dimensao.bidimensional;

public class TrianguloRetangulo {
    
    // TODO 1: Atributos alterados para private
    private double cateto1;
    private double cateto2;
    private double hipotenusa;
    private double alturaHipotenusa;
    
    public TrianguloRetangulo() {
    }

    public TrianguloRetangulo(double cateto1, double cateto2, double hipotenusa, double alturaHipotenusa) {
        // TODO 25: Chamando os métodos set para validar e atribuir os valores
        setCateto1(cateto1);
        setCateto2(cateto2);
        setHipotenusa(hipotenusa);
        setAlturaHipotenusa(alturaHipotenusa);
    }
    
    // TODO 15: Método alterado para public 
    public double calcularArea(){
        double area = this.hipotenusa * this.alturaHipotenusa / 2.0;
        return area;
    }
    
    // TODO 21: Método alterado para public 
    public double calcularPerimetro(){
        double perimetro = this.cateto1 + this.cateto2 + this.hipotenusa;
        return perimetro;
    }

    // TODO 2 e 3: Métodos Getters e Setters com validação
    
    public double getCateto1() {
        return cateto1;
    }

    public void setCateto1(double cateto1) {
        if (cateto1 > 0) {
            this.cateto1 = cateto1;
        } else {
            System.out.println("Valor inválido para Cateto 1. O programa será encerrado.");
            System.exit(0); 
        }
    }

    public double getCateto2() {
        return cateto2;
    }

    public void setCateto2(double cateto2) {
        if (cateto2 > 0) {
            this.cateto2 = cateto2;
        } else {
            System.out.println("Valor inválido para Cateto 2. O programa será encerrado.");
            System.exit(0); 
        }
    }

    public double getHipotenusa() {
        return hipotenusa;
    }

    public void setHipotenusa(double hipotenusa) {
        if (hipotenusa > 0) {
            this.hipotenusa = hipotenusa;
        } else {
            System.out.println("Valor inválido para Hipotenusa. O programa será encerrado.");
            System.exit(0); 
        }
    }

    public double getAlturaHipotenusa() {
        return alturaHipotenusa;
    }

    public void setAlturaHipotenusa(double alturaHipotenusa) {
        if (alturaHipotenusa > 0) {
            this.alturaHipotenusa = alturaHipotenusa;
        } else {
            System.out.println("Valor inválido para Altura da Hipotenusa. O programa será encerrado.");
            System.exit(0); 
        }
    }
}