package com.product.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.product.entity.Product;

public class ProductDB {
	Connection con = null;
	
	
	public ProductDB() {
		try {
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/telusko","root","root");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}


	public void save(Product p) {
		String query = "insert into product(name, type, place, warranty) values(?,?,?,?)";
		try {
			PreparedStatement st = con.prepareStatement(query);
			st.setString(1, p.getName());
			st.setString(2, p.getType());
			st.setString(3, p.getPlace());
			st.setInt(4, p.getWarranty());
			st.execute();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}


	public List<Product> getAll() {
		List<Product> products = new ArrayList<>();
		String query = "select name, type, place, warranty from product ";
		try {
			PreparedStatement st = con.prepareStatement(query);
			
			ResultSet rs = st.executeQuery();  // execute will not return the data that's why executeQuery
			while(rs.next()) {
				Product p = new Product();
				p.setName(rs.getString(1));  // set the values of resultset to p
				p.setType(rs.getString(2));
				p.setPlace(rs.getString(3));
				p.setWarranty(rs.getInt(4));
				products.add(p);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return products;
		
	}


	public List<Product> getProductByName(String name) {
		List<Product> products = new ArrayList<>();
		String query = "SELECT * FROM product WHERE name = ?";
		try {
			PreparedStatement st = con.prepareStatement(query);
			st.setString(1, name);
			ResultSet rs = st.executeQuery();  // execute will not return the data that's why executeQuery
			while(rs.next()) {
				Product p = new Product();
				p.setName(rs.getString("name"));  // set the values of resultset to p
				p.setType(rs.getString("type"));
				p.setPlace(rs.getString("place"));
				p.setWarranty(rs.getInt("warranty"));
				products.add(p);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return products;
	}
}
