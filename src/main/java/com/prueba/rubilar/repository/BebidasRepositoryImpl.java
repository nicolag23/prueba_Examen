package com.prueba.rubilar.repository;

import com.prueba.rubilar.dao.BebidasDao;
import com.prueba.rubilar.dao.BebidasDaoException;
import com.prueba.rubilar.dao.BebidasDaoImpl;
import com.prueba.rubilar.model.Bebida;

import java.util.List;

public class BebidasRepositoryImpl implements BebidasRepository {
    private final BebidasDao dao;

    public BebidasRepositoryImpl() {
        this.dao = new BebidasDaoImpl();
    }

    @Override
    public List<Bebida> obtenerBebidas() throws BebidasDaoException {
        return this.dao.obtenerBebidas();
    }

    @Override
    public Bebida obtenerBebidaPorId(Long id) throws BebidasDaoException {
        return this.dao.obtenerBebidaPorId(id);
    }

    @Override
    public void crearBebida(Bebida bebida) throws BebidasDaoException {
        this.dao.crearBebida(bebida);
    }

    @Override
    public void actualizarBebida(Long id, Bebida bebida) throws BebidasDaoException {
        this.dao.actualizarBebida(id, bebida);
    }

    @Override
    public void eliminarBebidaPorId(Long id) throws BebidasDaoException {
        this.dao.eliminarBebidaPorId(id);
    }
}