public class Funcionario {
    String nome;
    int horasTrabalhadas;
    double valorHora;

    double calcularSalario() {
        return horasTrabalhadas * valorHora;
    }
  
    public static void main(String[] args) {
        Funcionario f = new Funcionario();
        f.nome = "Davi";
        f.horasTrabalhadas = 40;
        f.valorHora = 25;

        System.out.println("Salário: " + f.calcularSalario());
    }
}
