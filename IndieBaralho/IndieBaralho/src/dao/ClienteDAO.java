package dao;

import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;
import dados.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ClienteDAO {

    public List<Cliente> buscarTodos() {
        List<Cliente> lista = new ArrayList<>();
        Connection cn = Conexao.getConexao();
        try {
            String sql = "SELECT * FROM cliente;";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Cliente c = new Cliente(rs.getInt("id_cliente"), rs.getString("nome"), rs.getString("telefone"), rs.getString("email"));
                lista.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar clientes: " + e.getMessage());
        }
        return lista;
    }

    public boolean salvar(Cliente cliente) {
        Connection cn = Conexao.getConexao();
        try {
            String sql = "INSERT INTO cliente (nome, telefone, email) VALUES (?, ?, ?);";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, cliente.getNome());
            ps.setString(2, cliente.getTelefone());
            ps.setString(3, cliente.getEmail());
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao salvar cliente: " + e.getMessage());
            return false;
        }
    }
}