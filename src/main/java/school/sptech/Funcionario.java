package school.sptech;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Funcionario {

    private Integer id;
    private String nome;
    private String cpf;
    private Integer salario;

    public Funcionario(String nome, String cpf, Integer salario) {
        this.nome = nome;
        this.cpf = cpf;
        this.salario = salario;
    }

    public Funcionario(Integer id, String nome, String cpf, Integer salario) {
        this(nome, cpf, salario);
        this.id = id;
    }

    public Integer calcularSalarioFinal() {
        return salario;
    }

    // métodos que a subclasse sobrescreve para salvar no banco

    protected String getTipo() {
        return "FUNCIONARIO";
    }

    protected String getDepartamento() {
        return null;
    }

    protected Integer getBonus() {
        return null;
    }

    // banco de dados

    public void inserir() throws SQLException {
        String sql = "INSERT INTO funcionario (nome, cpf, salario, tipo, departamento, bonus) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, nome);
            ps.setString(2, cpf);
            ps.setInt(3, salario);
            ps.setString(4, getTipo());
            ps.setString(5, getDepartamento());
            ps.setObject(6, getBonus());
            ps.executeUpdate();

            ResultSet chaves = ps.getGeneratedKeys();
            if (chaves.next()) {
                id = chaves.getInt(1);
            }
        }
    }

    public static List<Funcionario> listar() throws SQLException {
        return consultar("SELECT * FROM funcionario ORDER BY id", null);
    }

    public static List<Funcionario> buscarPorNome(String nome) throws SQLException {
        return consultar("SELECT * FROM funcionario WHERE nome LIKE ? ORDER BY nome", "%" + nome + "%");
    }

    private static List<Funcionario> consultar(String sql, String filtro) throws SQLException {
        List<Funcionario> lista = new ArrayList<>();

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (filtro != null) {
                ps.setString(1, filtro);
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Integer id = rs.getInt("id");
                String nome = rs.getString("nome");
                String cpf = rs.getString("cpf");
                Integer salario = rs.getInt("salario");

                if (rs.getString("tipo").equals("GERENTE")) {
                    lista.add(new Gerente(id, nome, cpf, salario,
                            rs.getString("departamento"), rs.getInt("bonus")));
                } else {
                    lista.add(new Funcionario(id, nome, cpf, salario));
                }
            }
        }
        return lista;
    }


    public Integer getId() { return id; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public Integer getSalario() { return salario; }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " | CPF: " + cpf
                + " | Salário: R$ " + salario
                + " | Salário final: R$ " + calcularSalarioFinal();
    }
}
