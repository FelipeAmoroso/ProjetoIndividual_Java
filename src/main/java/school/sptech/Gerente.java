package school.sptech;

public class Gerente extends Funcionario {

    private String departamento;
    private Integer bonus;

    public Gerente(String nome, String cpf, Integer salario, String departamento, Integer bonus) {
        super(nome, cpf, salario);
        this.departamento = departamento;
        this.bonus = bonus;
    }

    public Gerente(Integer id, String nome, String cpf, Integer salario, String departamento, Integer bonus) {
        super(id, nome, cpf, salario);
        this.departamento = departamento;
        this.bonus = bonus;
    }

    @Override
    public Integer calcularSalarioFinal() {
        return getSalario() + bonus;
    }

    @Override
    protected String getTipo() {
        return "GERENTE";
    }

    @Override
    protected String getDepartamento() {
        return departamento;
    }

    @Override
    protected Integer getBonus() {
        return bonus;
    }

    @Override
    public String toString() {
        return super.toString() + " | GERENTE - Depto: " + departamento + " | Bônus: R$ " + bonus;
    }
}
