package org.tsiry;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {
    public List<Category> getAllCategories(){
        List<Category> categories = new ArrayList<>();
        String sql="select id, name from product_category";

        try(Connection conn = new DBConnection().getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();) {
            while (rs.next()) {
                Category category = new Category();
                category.setId(rs.getInt("id"));
                category.setName(rs.getString("name"));

                categories.add(category);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return categories;
    }
    public List<Product> getProductList(int page, int size){
        List<Product> products = new ArrayList<>();
        int offset = (page - 1) * size;
        String sql="select id, name, price, creation_datetime from product limit ? offset ?";

        try(Connection connection = new DBConnection().getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, size);
            statement.setInt(2, offset);

            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                Product product = new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getTimestamp("creation_datetime").toInstant()
                );

                products.add(product);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return products;
    }


    public List<Product> getProductsByCriteria(String productName, String categoryName, Instant creationMin, Instant creationMax){
        StringBuilder sql = new StringBuilder(
                "select id, name, price, creation_datetime from Product p"
        );

        List<String> conditions = new ArrayList<>();
        List<Object> parameters = new ArrayList<>();

        if(productName != null && !productName.trim().isEmpty()){
            conditions.add("p.name ilike ?");
            parameters.add("%" + productName + "%");
        }

        if(categoryName != null && !categoryName.trim().isEmpty()){
            sql = new StringBuilder( "select p.id, p.name, p.price, p.creation_datetime from Product p "+
                    "join Product_category pc on p.id = pc.product_id ");
            conditions.add("pc.name ilike ?");
            parameters.add("%" + categoryName + "%");
        }

        if(creationMin != null){
            conditions.add("p.creation_datetime >= ?");
            parameters.add(Timestamp.from(creationMin));
        }

        if(creationMax != null){
            conditions.add("p.creation_datetime <= ?");
            parameters.add(Timestamp.from(creationMax));
        }

        if(conditions.size() > 0){
            sql.append(" where ");
            sql.append(String.join(" and ", conditions));
        }


        List<Product> products = new ArrayList<>();

        try(Connection connection = new DBConnection().getConnection();
        PreparedStatement statement = connection.prepareStatement(sql.toString())) {
            for (int i=0; i<parameters.size(); i++){
                Object param = parameters.get(i);
                if(param instanceof String){
                    statement.setString(i + 1, (String) param);
                }else if(param instanceof Timestamp){
                    statement.setTimestamp(i + 1, (Timestamp) param);
                }
            }

            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                Product product = new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getTimestamp("creation_datetime").toInstant()
                );
                products.add(product);
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        return products;
    }


    public List<Product> getProductsByCriteria(
            String productName,
            String categoryName,
            Instant creationMin,
            Instant creationMax,
            int page,
            int size
    )
    {
        StringBuilder sql = new StringBuilder(
                "select id, name, price, creation_datetime from Product p"
        );

        List<String> conditions = new ArrayList<>();
        List<Object> parameters = new ArrayList<>();

        if(productName != null && !productName.trim().isEmpty()){
            conditions.add("p.name ilike ?");
            parameters.add("%" + productName + "%");
        }

        if(categoryName != null && !categoryName.trim().isEmpty()){
            sql = new StringBuilder( "select p.id, p.name, p.price, p.creation_datetime from Product p "+
                    "join Product_category pc on p.id = pc.product_id ");
            conditions.add("pc.name ilike ?");
            parameters.add("%" + categoryName + "%");
        }

        if(creationMin != null){
            conditions.add("p.creation_datetime >= ?");
            parameters.add(Timestamp.from(creationMin));
        }

        if(creationMax != null){
            conditions.add("p.creation_datetime <= ?");
            parameters.add(Timestamp.from(creationMax));
        }

        if(conditions.size() > 0){
            sql.append(" where ");
            sql.append(String.join(" and ", conditions));
        }
        sql.append(" limit ? offset ? ");


        List<Product> products = new ArrayList<>();
        int offset = (page - 1) * size;

        try(Connection connection = new DBConnection().getConnection();
            PreparedStatement statement = connection.prepareStatement(sql.toString())) {


            for (int i=0; i<parameters.size(); i++){
                Object param = parameters.get(i);
                if(param instanceof String){
                    statement.setString(i + 1, (String) param);
                }else if(param instanceof Timestamp){
                    statement.setTimestamp(i + 1, (Timestamp) param);
                }
            }
            int index = parameters.size() + 1;
            statement.setInt(index, size);
            statement.setInt(index + 1, offset);

            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                Product product = new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getTimestamp("creation_datetime").toInstant()
                );
                products.add(product);
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        return products;
    }
}
