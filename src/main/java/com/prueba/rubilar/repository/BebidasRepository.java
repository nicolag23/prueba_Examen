package com.prueba.rubilar.repository;

import com.prueba.rubilar.dao.BebidasDaoException;
import com.prueba.rubilar.model.Bebida;
import java.util.List;

public interface BebidasRepository {
    List<Bebida> obtenerBebidas() throws BebidasDaoException;
    Bebida obtenerBebidaPorId(Long id) throws BebidasDaoException;
    void crearBebida(Bebida bebida) throws BebidasDaoException;
    void actualizarBebida(Long id, Bebida bebida) throws BebidasDaoException;
    void eliminarBebidaPorId(Long id) throws BebidasDaoException;
}