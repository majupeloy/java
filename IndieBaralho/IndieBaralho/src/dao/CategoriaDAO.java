package dao;

import dados.Categoria;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {

    public boolean salvar(Categoria categoria) {
        Connection cn = Conexao.getConexao();
        try {
            String sql = "INSERT INTO categoria (nome) VALUES (?);";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, categoria.getNome());
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao salvar categoria: " + e.getMessage());
            return false;
        }
    }

    public List<Categoria> buscarTodas() {
        List<Categoria> lista = new ArrayList<>();
        Connection cn = Conexao.getConexao();
        try {
            String sql = "SELECT * FROM categoria;";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Categoria c = new Categoria(rs.getInt("id_categoria"), rs.getString("nome"));
                lista.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar categorias: " + e.getMessage());
        }
        return lista;
    }
}