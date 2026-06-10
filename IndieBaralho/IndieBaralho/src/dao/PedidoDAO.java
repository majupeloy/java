package dao;

import dados.Pedido;
import dados.ItemPedido;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    public boolean salvarPedidoComItens(Pedido pedido, List<ItemPedido> itens) {
        return true;
    }

    public boolean excluir(int idPedido) {
        Connection cn = Conexao.getConexao();
        try {
            PreparedStatement psItens = cn.prepareStatement("DELETE FROM item_pedido WHERE id_pedido = ?;");
            psItens.setInt(1, idPedido);
            psItens.execute();

            PreparedStatement psPedido = cn.prepareStatement("DELETE FROM pedido WHERE id_pedido = ?;");
            psPedido.setInt(1, idPedido);
            psPedido.execute();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Pedido> buscarTodos() {
        List<Pedido> lista = new ArrayList<>();
        Connection cn = Conexao.getConexao();
        String sql = "SELECT id_pedido, id_cliente, data_pedido, valor_total FROM pedido ORDER BY id_pedido DESC;";

        try (PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Pedido p = new Pedido();
                p.setIdPedido(rs.getInt("id_pedido"));
                p.setIdCliente(rs.getInt("id_cliente"));

                if (rs.getTimestamp("data_pedido") != null) {
                    p.setDataPedido(rs.getTimestamp("data_pedido").toString());
                } else {
                    p.setDataPedido("");
                }

                p.setValorTotal(rs.getDouble("valor_total"));
                lista.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar pedidos: " + e.getMessage());
        }
        return lista;
    }
}