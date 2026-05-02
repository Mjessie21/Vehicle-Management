package org.example.dao;

import org.example.controller.JarmuController;
import org.example.model.Jarmu;
import org.example.util.ConfigManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class JarmuSQLiteDAO implements JarmuDAO{



    private static final class InstanceHolder{
        private static final JarmuSQLiteDAO INSTANCE = new JarmuSQLiteDAO();
    }

    public static JarmuSQLiteDAO getInstance() {
        return JarmuSQLiteDAO.InstanceHolder.INSTANCE;
    }

    private static String CONNSTR;

    private  JarmuSQLiteDAO() {

        try{
            CONNSTR = ConfigManager.getValue("db.path");
            Class.forName("org.sqlite.JDBC");
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }
    }




    @Override
    public List<Jarmu> findAll() {
        List<Jarmu> result = new ArrayList<>();

        try(Connection c = DriverManager.getConnection(CONNSTR);
            PreparedStatement stmt = c.prepareStatement(Query.SELECT.command);
            ResultSet rs = stmt.executeQuery())
        {
            while(rs.next()){
                Jarmu jarmu = new Jarmu();
                jarmu.setRendszam(rs.getString("rendszam"));
                jarmu.setKategoria(Jarmu.Kategoria.valueOf(rs.getString("kategoria")));
                jarmu.setMuszaki((1 == rs.getInt("muszaki")));


                result.add(jarmu);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public boolean add(Jarmu jarmu) {
        try(Connection c = DriverManager.getConnection(CONNSTR);
            PreparedStatement pst = c.prepareStatement(Query.INSERT.command, Statement.RETURN_GENERATED_KEYS))
        {
            pst.setString(1,jarmu.getRendszam());
            pst.setString(2, jarmu.getKategoria().name());
            pst.setInt(3, jarmu.isMuszaki() ? 1 : 0 );


            int affectedRows = pst.executeUpdate();

            return affectedRows == 1;

        }catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }




    private enum Query{
        SELECT("SELECT * FROM jarmu;--"),
        INSERT("INSERT INTO jarmu (rendszam, kategoria, muszaki) VALUES(?,?,?);--");



        private String command;

        Query(String command) {
            this.command = command;
        }

        public String getCommand() {
            return command;
        }
}}
