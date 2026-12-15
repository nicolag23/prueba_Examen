package com.prueba.rubilar.dao;

import com.prueba.rubilar.database.ConexionDB;
import com.prueba.rubilar.model.Bebida;
import com.prueba.rubilar.model.Cafe;
import com.prueba.rubilar.model.Te;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BebidasDaoImpl implements BebidasDao {

    private static final String LISTAR = "SELECT "
            + "id, esFria, descripcion, volumenMl, precio, llevaLeche, tipoCafe, esOrganico, variedad, categoria "
            + "FROM bebidas ORDER BY id";

    private static final String CREAR = "INSERT INTO bebidas "
            + "(esFria, descripcion, volumenMl, precio, llevaLeche, tipoCafe, esOrganico, variedad, categoria) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String ACTUALIZAR = "UPDATE bebidas SET "
            + "esFria = ?, descripcion = ?, volumenMl = ?, precio = ?, "
            + "llevaLeche = ?, tipoCafe = ?, esOrganico = ?, variedad = ?, categoria = ? "
            + "WHERE id = ?";

    private static final String ELIMINAR = "DELETE FROM bebidas WHERE id = ?";

    private static final String BUSCAR_POR_ID = "SELECT "
            + "id, esFria, descripcion, volumenMl, precio, llevaLeche, tipoCafe, esOrganico, variedad, categoria "
            + "FROM bebidas WHERE id = ?";

    @Override
    public List<Bebida> obtenerBebidas() throws BebidasDaoException {
        List<Bebida> listado = new ArrayList<>();
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(LISTAR);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                listado.add(mapearBebida(rs));
            }
        } catch (SQLException ex) {
            System.out.println("Error SQL: " + ex.getMessage());
            throw new BebidasDaoException("Error SQL al listar bebidas: " + ex.getMessage());
        }
        return listado;
    }

    @Override
    public Bebida obtenerBebidaPorId(Long id) throws BebidasDaoException {
        Bebida bebida = null;
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(BUSCAR_POR_ID)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    bebida = mapearBebida(rs);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error SQL: " + ex.getMessage());
            throw new BebidasDaoException("Error SQL al buscar bebida por ID: " + ex.getMessage());
        }
        return bebida;
    }

    @Override
    public void crearBebida(Bebida bebida) throws BebidasDaoException {
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(CREAR)) {

            if (bebida instanceof Cafe) {
                Cafe c = (Cafe) bebida;
                ps.setBoolean(1, c.isEsFria());
                ps.setString(2, c.getDescripcion());
                ps.setInt(3, c.getVolumenMl());
                ps.setDouble(4, c.getPrecio());
                ps.setBoolean(5, c.isLlevaLeche());
                ps.setString(6, c.getTipoCafe());
                ps.setBoolean(7, false);
                ps.setString(8, null);
                ps.setString(9, "cafe");
                ps.executeUpdate();
            } else if (bebida instanceof Te) {
                Te t = (Te) bebida;
                ps.setBoolean(1, t.isEsFria());
                ps.setString(2, t.getDescripcion());
                ps.setInt(3, t.getVolumenMl());
                ps.setDouble(4, t.getPrecio());
                ps.setBoolean(5, false);
                ps.setString(6, null);
                ps.setBoolean(7, t.isEsOrganico());
                ps.setString(8, t.getVariedad());
                ps.setString(9, "te");
                ps.executeUpdate();
            }
        } catch (SQLException ex) {
            System.out.println("Error SQL: " + ex.getMessage());
            throw new BebidasDaoException("Error SQL al crear bebida: " + ex.getMessage());
        }
    }

    @Override
    public void actualizarBebida(Long id, Bebida bebida) throws BebidasDaoException {
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(ACTUALIZAR)) {

            if (bebida instanceof Cafe) {
                Cafe c = (Cafe) bebida;
                ps.setBoolean(1, c.isEsFria());
                ps.setString(2, c.getDescripcion());
                ps.setInt(3, c.getVolumenMl());
                ps.setDouble(4, c.getPrecio());
                ps.setBoolean(5, c.isLlevaLeche());
                ps.setString(6, c.getTipoCafe());
                ps.setBoolean(7, false);
                ps.setString(8, null);
                ps.setString(9, "cafe");
                ps.setLong(10, id);
                ps.executeUpdate();
            } else if (bebida instanceof Te) {
                Te t = (Te) bebida;
                ps.setBoolean(1, t.isEsFria());
                ps.setString(2, t.getDescripcion());
                ps.setInt(3, t.getVolumenMl());
                ps.setDouble(4, t.getPrecio());
                ps.setBoolean(5, false);
                ps.setString(6, null);
                ps.setBoolean(7, t.isEsOrganico());
                ps.setString(8, t.getVariedad());
                ps.setString(9, "te");
                ps.setLong(10, id);
                ps.executeUpdate();
            }
        } catch (SQLException ex) {
            System.out.println("Error SQL: " + ex.getMessage());
            throw new BebidasDaoException("Error SQL al actualizar bebida: " + ex.getMessage());
        }
    }

    @Override
    public void eliminarBebidaPorId(Long id) throws BebidasDaoException {
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(ELIMINAR)) {

            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error SQL: " + ex.getMessage());
            throw new BebidasDaoException("Error SQL al eliminar bebida: " + ex.getMessage());
        }
    }

    private Bebida mapearBebida(ResultSet rs) throws SQLException {
        String categoria = rs.getString("categoria");
        long id = rs.getLong("id");
        boolean esFria = rs.getBoolean("esFria");
        String descripcion = rs.getString("descripcion");
        int volumenMl = rs.getInt("volumenMl");
        double precio = rs.getDouble("precio");

        if ("cafe".equals(categoria)) {
            boolean llevaLeche = rs.getBoolean("llevaLeche");
            String tipoCafe = rs.getString("tipoCafe");
            return new Cafe(id, esFria, descripcion, volumenMl, precio, llevaLeche, tipoCafe);
        } else if ("te".equals(categoria)) {
            boolean esOrganico = rs.getBoolean("esOrganico");
            String variedad = rs.getString("variedad");
            return new Te(id, esFria, descripcion, volumenMl, precio, esOrganico, variedad);
        }
        return null;
    }
}