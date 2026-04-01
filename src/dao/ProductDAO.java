package dao;

import connection.ConnectionFactory;
import model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {
    public void inserirProduto(Product produto){
        String sql = "INSERT INTO produto (nome, preco, qtd) VALUES (?, ?, ?)";

        try(Connection conn = ConnectionFactory.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, produto.getNome());
            stmt.setDouble(2, produto.getPreco());
            stmt.setInt(3, produto.getQuantidade());
            stmt.executeUpdate();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void removerProduto(int id){
        String sql = "DELETE FROM produto WHERE idproduto = ?";
        try(Connection conn = ConnectionFactory.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public List<Product> listarProdutos(){
        List<Product> produtos = new ArrayList<>();
        String sql = "SELECT * FROM produto";
        try( Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery();){


            while(rs.next()){
                Product p = new Product();
                p.setId(rs.getInt("idProduto"));
                p.setNome(rs.getString("nome"));
                p.setPreco(rs.getDouble("preco"));
                p.setQuantidade(rs.getInt("qtd"));

                produtos.add(p);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return produtos;
    }

    public void atualizarProduto(Product p){
        String sql = "UPDATE produto SET nome = ?, preco = ?, qtd = ? WHERE idproduto = " + p.getId();
        try(Connection conn = ConnectionFactory.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, p.getNome());
            stmt.setDouble(2, p.getPreco());
            stmt.setInt(3, p.getQuantidade());
            stmt.executeUpdate();
        }catch(SQLException e){
            e.printStackTrace();
        }

    }
}
