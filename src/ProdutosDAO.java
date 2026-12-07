/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;


public class ProdutosDAO {

    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();

    /**
     * Grava o produto na tabela produtos.
     * @return true se o produto foi cadastrado; false se houve erro
     */
    public boolean cadastrarProduto (ProdutosDTO produto){

        conn = new conectaDAO().connectDB();
        if (conn == null) {
            return false;
        }

        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";
        try {
            prep = conn.prepareStatement(sql);
            prep.setString(1, produto.getNome());
            prep.setInt(2, produto.getValor());
            prep.setString(3, produto.getStatus());
            return prep.executeUpdate() == 1;
        } catch (SQLException erro) {
            System.err.println("Erro ao cadastrar o produto: " + erro.getMessage());
            return false;
        } finally {
            fecharConexao();
        }
    }

    /**
     * Busca todos os produtos cadastrados na tabela produtos, em ordem de ID.
     * @return lista de produtos (vazia se não houver produtos ou se houver erro)
     */
    public ArrayList<ProdutosDTO> listarProdutos(){

        listagem = new ArrayList<>();
        conn = new conectaDAO().connectDB();
        if (conn == null) {
            return listagem;
        }

        String sql = "SELECT id, nome, valor, status FROM produtos ORDER BY id";
        try {
            prep = conn.prepareStatement(sql);
            resultset = prep.executeQuery();
            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));
                listagem.add(produto);
            }
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao listar os produtos: " + erro.getMessage());
        } finally {
            fecharConexao();
        }
        return listagem;
    }

    /**
     * Busca no banco apenas os produtos com status "Vendido", em ordem de ID.
     * @return lista de produtos vendidos (vazia se não houver vendas ou se houver erro)
     */
    public ArrayList<ProdutosDTO> listarProdutosVendidos(){

        ArrayList<ProdutosDTO> vendidos = new ArrayList<>();
        conn = new conectaDAO().connectDB();
        if (conn == null) {
            return vendidos;
        }

        String sql = "SELECT id, nome, valor, status FROM produtos WHERE status = 'Vendido' ORDER BY id";
        try {
            prep = conn.prepareStatement(sql);
            resultset = prep.executeQuery();
            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));
                vendidos.add(produto);
            }
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao listar os produtos vendidos: " + erro.getMessage());
        } finally {
            fecharConexao();
        }
        return vendidos;
    }

    /**
     * Vende um produto: muda o status dele para "Vendido".
     * Só altera produtos que existem e que ainda não foram vendidos.
     * @param id ID do produto
     * @return true se o produto foi vendido; false se não existe, já estava vendido ou houve erro
     */
    public boolean venderProduto(int id){

        conn = new conectaDAO().connectDB();
        if (conn == null) {
            return false;
        }

        String sql = "UPDATE produtos SET status = 'Vendido' WHERE id = ? AND status <> 'Vendido'";
        try {
            prep = conn.prepareStatement(sql);
            prep.setInt(1, id);
            return prep.executeUpdate() == 1;
        } catch (SQLException erro) {
            System.err.println("Erro ao vender o produto: " + erro.getMessage());
            return false;
        } finally {
            fecharConexao();
        }
    }

    private void fecharConexao() {
        try {
            if (resultset != null) {
                resultset.close();
            }
            if (prep != null) {
                prep.close();
            }
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException erro) {
            // a conexão já estava fechada
        }
    }


}
