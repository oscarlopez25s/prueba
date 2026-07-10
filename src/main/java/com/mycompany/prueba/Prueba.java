/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prueba;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;

/**
 *
 * @author noela
 */
public class Prueba {
 /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String url="jdbc:postgresql://localhost:5432/libreria";
        String usuario="postgres";
        String password="1234";
        Connection objConnection = null;
        
        try{
            objConnection=DriverManager.getConnection(url, usuario, password);
            if(objConnection!=null){
                System.out.println("Si se pudo conectar");
            }
        }catch(SQLException e){
            System.err.println("No se pudo conectar");
            System.err.println(e.toString());
        }
        
        try{
            Statement objStatement = objConnection.createStatement();
            String query = "SELECT * FROM libros";
            ResultSet objRS = objStatement.executeQuery(query);
            int fila = 1;
        
            while(objRS.next()){
                if(fila == 1){
            String isbn = objRS.getString("isbn");
            System.out.println("ISBN: " + isbn);
            }else if(fila == 2){
            String titulo = objRS.getString("titulo");
            System.out.println("Titulo: " + titulo);

        }else if(fila == 3){
            String autor = objRS.getString("autor");
            System.out.println("Autor: " + autor);

        }else if(fila == 4){
            String precio = objRS.getString(4);
            System.out.println("Precio: " + precio);

        }else if(fila == 5){
            String paginas = objRS.getString("paginas");
            System.out.println("Paginas: " + paginas);

        }else{
            objRS.getString("titulo");
        }

        fila++;
    }
                
           
                
            
            }catch(SQLException es){
              System.err.println("error al ejecutar query");
             System.err.println(es.toString());
                }
        
        /*try{
            Statement objStatement=objConnection.createStatement();
            ResultSet objRS = objStatement.executeQuery("select * from libros");
            
            while(objRS.next()){
                if(objRS.getString("titulo").equals("El principito")){
                    String isbn=objRS.getString("isbn");
                    String titulo=objRS.getString(2);
                    String autor=objRS.getString("autor");
                    String precio=objRS.getString(4);
                    String paginas=objRS.getString("paginas");
                    
                    System.out.println("ISBN: " + isbn);
                    System.out.println("Titulo: " + titulo);
                    System.out.println("Autor: " + autor);
                    System.out.println("Precio: " + precio);
                    System.out.println("Paginas: " + paginas);
                }
            }
        }catch(SQLException e){
            System.err.println("Error en el query");
            System.err.println(e.toString());
        }
        
        
        
        try{
            String query="insert into libros (isbn, titulo, autor, precio, paginas) values (?, ?, ?, ?, ?)";
            PreparedStatement objPS=objConnection.prepareStatement(query);
            objPS.setString(1, "76556789");
            objPS.setString(2, "El principito");
            objPS.setString(3, "Antoine de Saint");
            objPS.setFloat(4, 150);
            objPS.setInt(5, 60);
            
            int filasinsertadas=objPS.executeUpdate();
            if(filasinsertadas==0){
                System.err.println("no se inserto nada");
            }else{
                System.out.println("se insertaron los datos");
            }
            
        }catch(SQLException e){
            System.err.println("error al ejecutar query");
            System.err.println(e.toString());
        }*/
        
        
    }
    
}