package es.curso.oliver.repository;

import es.curso.oliver.domain.Obra;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ObraRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Obra> rowMapper = (rs, rowNum) -> {
        Obra obra = new Obra();
        obra.setId(rs.getLong("id"));
        obra.setNombre(rs.getString("nombre"));
        obra.setPrecio(rs.getDouble("precio"));
        return obra;
    };

    public ObraRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Obra> buscarTodos() {
        return jdbcTemplate.query("SELECT * FROM OBRA", rowMapper);
    }

    public Optional<Obra> buscarPorId(Long id) {
        List<Obra> result = jdbcTemplate.query("SELECT * FROM OBRA WHERE id = ?", rowMapper, id);
        return result.stream().findFirst();
    }

    public int guardar(Obra obra) {
        return jdbcTemplate.update(
                "INSERT INTO OBRA (nombre, precio) VALUES (?, ?)",
                obra.getNombre(), obra.getPrecio()
        );
    }

    public int actualizar(Obra obra) {
        return jdbcTemplate.update(
                "UPDATE OBRA SET nombre = ?, precio = ? WHERE id = ?",
                obra.getNombre(), obra.getPrecio(), obra.getId()
        );
    }

    public int eliminarPorId(Long id) {
        return jdbcTemplate.update("DELETE FROM OBRA WHERE id = ?", id);
    }
}
