package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

import dados.Produto;

public class ProdutoDAO implements Persistir<Produto> {

    public List<Produto> buscarTodos() {
        List<Produto> lista = new ArrayList<>();
        Connection cn = Conexao.getConexao();
        try {
            String sql = "SELECT id_produto, nome, tipo, preco, quantidade, marca, id_categoria FROM produto;";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Produto p = new Produto();
                p.setIdProduto(rs.getInt("id_produto"));
                p.setNome(rs.getString("nome"));
                p.setTipo(rs.getString("tipo"));
                p.setPreco(rs.getDouble("preco"));
                p.setQuantidade(rs.getInt("quantidade"));
                p.setMarca(rs.getString("marca"));
                p.setIdCategoria(rs.getInt("id_categoria"));

                lista.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar produtos: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean salvar(Produto objeto) {
        Connection cn = Conexao.getConexao();
        try {
            if (objeto.getIdProduto() == -1) {
                PreparedStatement ps = cn.prepareStatement(
                        "INSERT INTO produto(nome, tipo, preco, quantidade, marca, id_categoria) " +
                                "VALUES(?, ?, ?, ?, ?, ?);"
                );
                ps.setString(1, objeto.getNome());
                ps.setString(2, objeto.getTipo());
                ps.setDouble(3, objeto.getPreco());
                ps.setInt(4, objeto.getQuantidade());
                ps.setString(5, objeto.getMarca());
                ps.setInt(6, objeto.getIdCategoria());
                ps.execute();

                objeto.setIdProduto(this.buscarIDBanco(objeto));
            } else {
                PreparedStatement ps = cn.prepareStatement(
                        "UPDATE produto SET nome = ?, tipo = ?, preco = ?, quantidade = ?, marca = ?, id_categoria = ? " +
                                "WHERE id_produto = ?;"
                );
                ps.setString(1, objeto.getNome());
                ps.setString(2, objeto.getTipo());
                ps.setDouble(3, objeto.getPreco());
                ps.setInt(4, objeto.getQuantidade());
                ps.setString(5, objeto.getMarca());
                ps.setInt(6, objeto.getIdCategoria());
                ps.setInt(7, objeto.getIdProduto());
                ps.execute();
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("Erro de integridade dos dados! Verifique se a categoria informada existe.");
            return false;
        } catch (SQLException e) {
            System.err.println("Erro ao salvar o produto no banco.");
            e.printStackTrace();
            return false;
        }
        return true;
    }

    @Override
    public boolean excluir(int id) {
        Connection cn = Conexao.getConexao();
        try {
            PreparedStatement ps = cn.prepareStatement(
                    "DELETE FROM produto WHERE id_produto = ?;"
            );
            ps.setInt(1, id);
            ps.execute();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    @Override
    public int buscarIDBanco(Produto objeto) {
        Connection cn = Conexao.getConexao();
        try {
            PreparedStatement ps = cn.prepareStatement(
                    "SELECT id_produto FROM produto WHERE nome = ? AND marca = ? " +
                            "ORDER BY id_produto DESC;"
            );
            ps.setString(1, objeto.getNome());
            ps.setString(2, objeto.getMarca());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar o ID do produto.");
        }
        return -1;
    }

    public Produto buscarPorID(int id) {
        Produto p = null;
        Connection cn = Conexao.getConexao();
        try {
            PreparedStatement ps = cn.prepareStatement(
                    "SELECT id_produto, nome, tipo, preco, quantidade, marca, id_categoria FROM produto WHERE id_produto = ?;"
            );
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                p = new Produto();
                p.setIdProduto(rs.getInt("id_produto"));
                p.setNome(rs.getString("nome"));
                p.setTipo(rs.getString("tipo"));
                p.setPreco(rs.getDouble("preco"));
                p.setQuantidade(rs.getInt("quantidade"));
                p.setMarca(rs.getString("marca"));
                p.setIdCategoria(rs.getInt("id_categoria"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }
}