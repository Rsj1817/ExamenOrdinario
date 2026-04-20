package mx.edu.utez.examenOrdinario;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import mx.edu.utez.examenOrdinario.model.equipo.Equipo;
import mx.edu.utez.examenOrdinario.model.equipo.EquipoRepository;
import mx.edu.utez.examenOrdinario.model.equipo.TipoEquipo;
import mx.edu.utez.examenOrdinario.model.prestamo.PrestamoRepository;
import mx.edu.utez.examenOrdinario.model.usuario.TipoUsuario;
import mx.edu.utez.examenOrdinario.model.usuario.Usuario;
import mx.edu.utez.examenOrdinario.model.usuario.UsuarioRepository;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ExamenOrdinarioApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private PrestamoRepository prestamoRepository;

	@Autowired
	private EquipoRepository equipoRepository;

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void solicitarPrestamoDebeAceptarJson() throws Exception {
		prestamoRepository.deleteAll();
		equipoRepository.deleteAll();
		usuarioRepository.deleteAll();

		Usuario usuario = new Usuario();
		usuario.setNombre("Ana");
		usuario.setEmail("ana@test.com");
		usuario.setTipoUsuario(TipoUsuario.NORMAL);
		usuario.setActivo(true);
		usuario = usuarioRepository.save(usuario);

		Equipo equipo = new Equipo();
		equipo.setNombre("Laptop Dell");
		equipo.setTipo(TipoEquipo.LAPTOP);
		equipo.setDisponible(true);
		equipo = equipoRepository.save(equipo);

		String body = """
				{
				  "fechaSolicitud": "2026-04-20",
				  "fechaDevolucion": "2026-04-25",
				  "usuarioId": %d,
				  "equipoId": %d
				}
				""".formatted(usuario.getId(), equipo.getId());

		mockMvc.perform(post("/api/prestamos/solicitar")
						.contentType(MediaType.APPLICATION_JSON)
						.content(body))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.estado").value("SOLICITADO"));
	}

}
