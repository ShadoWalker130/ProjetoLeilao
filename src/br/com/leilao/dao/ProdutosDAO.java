/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.leilao.dao;

import br.com.leilao.dto.ProdutosDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ProdutosDAO {

    Connection conn;
    PreparedStatement pstm;

    // Método para Salvar no Banco
    public void cadastrarProduto(ProdutosDTO produtoDTO) {
        conn = new ConectaDAO().connectDB();

        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?,?,?)";

        try {
            pstm = conn.prepareStatement(sql);
            pstm.setString(1, produtoDTO.getNome());
            pstm.setInt(2, produtoDTO.getValor());
            pstm.setString(3, produtoDTO.getStatus());

            pstm.execute();
            pstm.close();

            JOptionPane.showMessageDialog(null, "Cadastrado com sucesso!");
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "ProdutosDAO Cadastrar: " + erro.getMessage());
        }
    }

    // Novo Método para Listar (Trazer do Banco)
    public ArrayList<ProdutosDTO> listarProdutos() {
        conn = new ConectaDAO().connectDB();
        String sql = "SELECT * FROM produtos";
        ArrayList<ProdutosDTO> lista = new ArrayList<>();

        try {
            pstm = conn.prepareStatement(sql);
            ResultSet rs = pstm.executeQuery();

            while (rs.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setNome(rs.getString("nome"));
                produto.setValor(rs.getInt("valor"));
                produto.setStatus(rs.getString("status"));

                lista.add(produto);
            }
            pstm.close();
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "ProdutosDAO Listar: " + erro.getMessage());
        }
        return lista;
    }
}