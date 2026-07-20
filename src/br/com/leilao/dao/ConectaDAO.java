/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.leilao.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectaDAO {
    
    public Connection connectDB(){
        Connection conn = null;
        
        try {
            // Substitua 'leilao' pelo nome do seu banco e insira suas credenciais
            String url = "jdbc:mysql://localhost:3306/leilao?useSSL=false";
            conn = DriverManager.getConnection(url, "root", "1234");
        } catch (SQLException erro){
            javax.swing.JOptionPane.showMessageDialog(null, "Erro na Conexão: " + erro.getMessage());
        }
        return conn;
    }
}