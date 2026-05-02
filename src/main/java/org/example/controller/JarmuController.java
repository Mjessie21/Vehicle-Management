package org.example.controller;

import org.example.dao.JarmuDAO;
import org.example.dao.JarmuSQLiteDAO;
import org.example.model.Jarmu;

import java.util.Collection;
import java.util.List;

public class JarmuController{

    private final JarmuDAO dao;

    private JarmuController() {
        this.dao = JarmuSQLiteDAO.getInstance();
    }

    private static final class InstanceHolder{
        private static final JarmuController INSTANCE = new JarmuController();
    }

    public static JarmuController getInstance() {
        return InstanceHolder.INSTANCE;
    }

    public Collection<Jarmu> findAll() {
        return dao.findAll();
    }


    public boolean add(Jarmu jarmu) {
        return dao.add(jarmu);
    }
}
