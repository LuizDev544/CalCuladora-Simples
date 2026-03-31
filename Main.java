interface IoperacaoMatematica {
        boolean validar();
        double calcular();
    }

abstract class operacaoMatematica implements IoperacaoMatematica {
        private double numero1;
        private double numero2;
        
        public operacaoMatematica(double numero1, double numero2) {
            this.numero1 = numero1;
            this.numero2 = numero2;
        }

        public double getNumerо1() {
            return this.numero1;
        }

        public double getNumero2() {
            return this.numero2;
        }

        public boolean validar() {
            return this.numero1 >= 0 && this.numero2 >= 0;
        }

        public double calcular() {
            if (this.validar()) {
                return this.realizarCalculo();
            } else {
                return -1;
            }
        }

        protected abstract double realizarCalculo();
}

class Soma extends operacaoMatematica {
    
    public Soma(double numero1, double numero2) {
        super(numero1, numero2);
    }

    @Override
    protected double realizarCalculo() {
        return this.getNumerо1() + this.getNumero2();
    }
}

class Subtracao extends operacaoMatematica {
    
    public Subtracao(double numero1, double numero2) {
        super(numero1, numero2);
    }

    @Override
    protected double realizarCalculo() {
        return this.getNumerо1() - this.getNumero2();
    }
}

class Multiplicacao extends operacaoMatematica {
    
    public Multiplicacao(double numero1, double numero2) {
        super(numero1, numero2);
    }

    @Override
    protected double realizarCalculo() {
        return this.getNumerо1() * this.getNumero2();
    }
}

class Divisao extends operacaoMatematica {
    
    public Divisao(double numero1, double numero2) {
        super(numero1, numero2);
    }

    @Override
    protected double realizarCalculo() {
        if (this.getNumero2() != 0) {
            return this.getNumerо1() / this.getNumero2();
        } else {
            return -1;
        }
    }
}

class FabricaOperacaomatematica {

    public IoperacaoMatematica criarOperacaoMatematica(
        double numero1,
        double numero2,
        String operacao
    ) {
        switch (operacao) {
            case "+":
                return new Soma(numero1, numero2);
            case "-":
                return new Subtracao(numero1, numero2);
            case "*":
                return new Multiplicacao(numero1, numero2);
            case "/":
                return new Divisao(numero1, numero2);
            default:
                throw new IllegalArgumentException("Operação inválida");
        }
    }

}

public class Main {
    public static void main(String[] args) {
        double numero1 = 4;
        double numero2 = 2;
        String operacao = "-";

        IoperacaoMatematica fabricaOperacaoMatematica = new FabricaOperacaomatematica().criarOperacaoMatematica(numero1, numero2, operacao);

        String resultado = fabricaOperacaoMatematica.calcular() != -1 ? String.valueOf(fabricaOperacaoMatematica.calcular()) : "Operação inválida";

        System.out.println("Resultado: " + resultado);
    }
}