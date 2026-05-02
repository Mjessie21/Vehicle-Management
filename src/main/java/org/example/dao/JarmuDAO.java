package org.example.dao;

import org.example.model.Jarmu;

import java.util.Collection;

public interface JarmuDAO {

    public Collection<Jarmu> findAll();

    public boolean add(Jarmu jarmu);
}
