package com.imc.repository;

import com.imc.model.Persona;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class ImcRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void insertar(Persona persona) {
        String sql = "INSERT INTO historicos_IMC (Nombre, Edad, Altura, Peso, Sexo, IMC) VALUES (?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
            persona.getNombre(),
            persona.getEdad(),
            persona.getAltura(),
            persona.getPeso(),
            persona.getSexo(),
            persona.getImc()
        );
    }

    public Persona leer(int id) {
        String sql = "SELECT * FROM historicos_IMC WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new PersonaRowMapper(), id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<Persona> listarTodos() {
        String sql = "SELECT * FROM historicos_IMC";
        return jdbcTemplate.query(sql, new PersonaRowMapper());
    }

    public void actualizar(Persona persona) {
        String sql = "UPDATE historicos_IMC SET Nombre=?, Edad=?, Altura=?, Peso=?, Sexo=?, IMC=? WHERE id=?";
        jdbcTemplate.update(sql,
            persona.getNombre(),
            persona.getEdad(),
            persona.getAltura(),
            persona.getPeso(),
            persona.getSexo(),
            persona.getImc(),
            persona.getId()
        );
    }

    public void borrar(int id) {
        String sql = "DELETE FROM historicos_IMC WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    private static class PersonaRowMapper implements RowMapper<Persona> {
        @Override
        public Persona mapRow(ResultSet rs, int rowNum) throws SQLException {
            Persona p = new Persona();
            p.setId(rs.getInt("id"));
            p.setNombre(rs.getString("Nombre"));
            p.setEdad(rs.getInt("Edad"));
            p.setAltura(rs.getDouble("Altura"));
            p.setPeso(rs.getDouble("Peso"));
            p.setSexo(rs.getString("Sexo"));
            p.setImc(rs.getDouble("IMC"));
            return p;
        }
    }
}
