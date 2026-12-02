package db;

import java.sql.*;
import java.time.LocalDate;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;
import domain.*;
import java.security.GeneralSecurityException;

public class GestorBD {

    private static final String URL = "jdbc:sqlite:gymtrack.db";

    // CONEXIÓN CON LA BASE DE DATOS
    //Funcion hecha con IA(chatGPT)
    private static Connection conectar() throws SQLException {
        Connection con = DriverManager.getConnection(URL);

        try (Statement st = con.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON");
        } catch (SQLException e) {
            con.close();
            throw e;
        }

        return con;
    }

    // CREACIÓN DE LAS TABLAS

    public static void inicializarBD() throws SQLException {

        try (Connection con = conectar();
             Statement st = con.createStatement()) {

            st.execute("CREATE TABLE IF NOT EXISTS rutinas ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "nombre TEXT NOT NULL, "
                    + "descripcion TEXT NOT NULL, "
                    + "grupo TEXT NOT NULL, "
                    + "dia TEXT NOT NULL)");

            st.execute("CREATE TABLE IF NOT EXISTS ejercicios_rutina ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "padre_id INTEGER NOT NULL REFERENCES rutinas(id) ON DELETE CASCADE, "
                    + "nombre TEXT NOT NULL, "
                    + "grupo TEXT NOT NULL, "
                    + "series INTEGER NOT NULL, "
                    + "repeticiones INTEGER NOT NULL, "
                    + "peso REAL NOT NULL, "
                    + "completado INTEGER NOT NULL)");

            st.execute("CREATE TABLE IF NOT EXISTS entrenamientos ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "fecha TEXT NOT NULL, "
                    + "titulo TEXT NOT NULL, "
                    + "grupo TEXT NOT NULL, "
                    + "duracion INTEGER NOT NULL, "
                    + "supero_marca INTEGER NOT NULL)");

            st.execute("CREATE TABLE IF NOT EXISTS ejercicios_entrenamiento ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "padre_id INTEGER NOT NULL REFERENCES entrenamientos(id) ON DELETE CASCADE, "
                    + "nombre TEXT NOT NULL, "
                    + "grupo TEXT NOT NULL, "
                    + "series INTEGER NOT NULL, "
                    + "repeticiones INTEGER NOT NULL, "
                    + "peso REAL NOT NULL, "
                    + "completado INTEGER NOT NULL)");

            st.execute("CREATE TABLE IF NOT EXISTS objetivos ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "descripcion TEXT NOT NULL, "
                    + "tipo TEXT NOT NULL, "
                    + "valor_inicial REAL NOT NULL, "
                    + "valor_objetivo REAL NOT NULL, "
                    + "fecha_limite TEXT NOT NULL, "
                    + "valor_actual REAL NOT NULL, "
                    + "estado TEXT NOT NULL)");

            st.execute("CREATE TABLE IF NOT EXISTS registros_peso ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "fecha TEXT NOT NULL, "
                    + "peso REAL NOT NULL, "
                    + "grasa REAL NOT NULL)");
            
            
            st.execute("CREATE TABLE IF NOT EXISTS migraciones (" + "nombre TEXT PRIMARY KEY)");
            
            // Crear la tabla para almacenar las cuentas de los usuarios
            st.execute("CREATE TABLE IF NOT EXISTS usuarios ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "nombre_usuario TEXT NOT NULL UNIQUE, "
                    + "contrasena_hash TEXT NOT NULL, "
                    + "salt TEXT NOT NULL)");
        }
        
    }
    
	 // ==================================================
	 // USUARIOS
	 // ==================================================
	
	 // Registrar una nueva cuenta en la base de datos
	 public static boolean registrarUsuario(
	         String nombreUsuario, char[] contrasena)
	         throws SQLException, GeneralSecurityException {
	
	     nombreUsuario = nombreUsuario.trim();
	
	     // Comprobar que los datos son válidos
	     if (nombreUsuario.isEmpty() || contrasena.length < 8) {
	         throw new IllegalArgumentException(
	                 "El usuario no puede estar vacío y la contraseña "
	                 + "debe tener al menos 8 caracteres.");
	     }
	
	     // Generar el salt y proteger la contraseña
	     String salt = SeguridadContraseña.generarSalt();
	
	     String hash = SeguridadContraseña.generarHash(
	             contrasena, salt);
	
	     // Insertar el usuario evitando nombres duplicados
	     String sql = "INSERT INTO usuarios "
	             + "(nombre_usuario, contrasena_hash, salt) "
	             + "VALUES (?, ?, ?) "
	             + "ON CONFLICT(nombre_usuario) DO NOTHING";
	
	     try (Connection con = conectar();
	          PreparedStatement ps = con.prepareStatement(sql)) {
	
	         ps.setString(1, nombreUsuario);
	         ps.setString(2, hash);
	         ps.setString(3, salt);
	
	         // Devuelve true si se ha creado la cuenta
	         return ps.executeUpdate() == 1;
	     }
	 }
	 
	// Comprobar las credenciales de un usuario
	 public static Usuario iniciarSesion(
	         String nombreUsuario, char[] contrasena)
	         throws SQLException, GeneralSecurityException {

	     // Buscar el usuario en la base de datos
	     String sql = "SELECT id, nombre_usuario, "
	             + "contrasena_hash, salt "
	             + "FROM usuarios WHERE nombre_usuario = ?";

	     try (Connection con = conectar();
	          PreparedStatement ps = con.prepareStatement(sql)) {

	         ps.setString(1, nombreUsuario.trim());

	         try (ResultSet rs = ps.executeQuery()) {

	             // Comprobar si existe el usuario
	             if (rs.next()) {

	                 String hash = rs.getString("contrasena_hash");
	                 String salt = rs.getString("salt");

	                 // Verificar la contraseña introducida
	                 if (SeguridadContraseña.verificarContrasena(
	                         contrasena, salt, hash)) {

	                     // Devolver el usuario autenticado
	                     return new Usuario(
	                             rs.getLong("id"),
	                             rs.getString("nombre_usuario"));
	                 }
	             }
	         }
	     }

	     // Usuario inexistente o contraseña incorrecta
	     return null;
	 }
    
    
    
    
    
    
    // ==================================================
    // RUTINAS
    // ==================================================

    public static void guardarRutinas(List<PlanRutina> datos)
            throws SQLException {

        try (Connection con = conectar()) {

            con.setAutoCommit(false);

            try (Statement st = con.createStatement();
                 PreparedStatement ps = con.prepareStatement(
                         "INSERT INTO rutinas (nombre, descripcion, grupo, dia) "
                         + "VALUES (?, ?, ?, ?)")) {

                st.executeUpdate("DELETE FROM rutinas");

                for (PlanRutina dato : datos) {

                    ps.setString(1, dato.getNombre());
                    ps.setString(2, dato.getDescripcion());
                    ps.setString(3, dato.getGrupoPrincipal().name());
                    ps.setString(4, dato.getDiaAsignado().name());

                    ps.executeUpdate();
                    //Final de funcion hecho con IA(chatGPT)
                    try (ResultSet rs = st.executeQuery(
                            "SELECT last_insert_rowid()")) {

                        rs.next();

                        guardarEjercicios(con, "ejercicios_rutina",
                                rs.getLong(1), dato.getEjercicios());
                    }
                }

                con.commit();

            } catch (SQLException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        }
    }

    public static List<PlanRutina> cargarRutinas()
            throws SQLException {

        List<PlanRutina> datos = new ArrayList<>();

        try (Connection con = conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                     "SELECT * FROM rutinas ORDER BY id")) {

            while (rs.next()) {

                PlanRutina dato = new PlanRutina(
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        GrupoMuscular.valueOf(rs.getString("grupo")),
                        DayOfWeek.valueOf(rs.getString("dia")));

                for (Ejercicio ejercicio : cargarEjercicios(
                        con, "ejercicios_rutina", rs.getLong("id"))) {

                    dato.agregarEjercicio(ejercicio);
                }

                datos.add(dato);
            }
        }

        return datos;
    }

    // ==================================================
    // ENTRENAMIENTOS
    // ==================================================

    public static void guardarEntrenamientos(List<Entrenamiento> datos)
            throws SQLException {

        try (Connection con = conectar()) {

            con.setAutoCommit(false);

            try (Statement st = con.createStatement();
                 PreparedStatement ps = con.prepareStatement(
                         "INSERT INTO entrenamientos "
                         + "(fecha, titulo, grupo, duracion, supero_marca) "
                         + "VALUES (?, ?, ?, ?, ?)")) {

                st.executeUpdate("DELETE FROM entrenamientos");

                for (Entrenamiento dato : datos) {

                    ps.setString(1, dato.getFecha().toString());
                    ps.setString(2, dato.getTitulo());
                    ps.setString(3, dato.getGrupo().name());
                    ps.setInt(4, dato.getDuracionMinutos());
                    ps.setBoolean(5, dato.isSuperoMarcaAnterior());

                    ps.executeUpdate();

                    try (ResultSet rs = st.executeQuery(
                            "SELECT last_insert_rowid()")) {

                        rs.next();

                        guardarEjercicios(con,
                                "ejercicios_entrenamiento",
                                rs.getLong(1),
                                dato.getEjerciciosRealizados());
                    }
                }

                con.commit();

            } catch (SQLException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        }
    }

    public static List<Entrenamiento> cargarEntrenamientos()
            throws SQLException {

        List<Entrenamiento> datos = new ArrayList<>();

        try (Connection con = conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                     "SELECT * FROM entrenamientos ORDER BY id")) {

            while (rs.next()) {

                Entrenamiento dato = new Entrenamiento(
                        LocalDate.parse(rs.getString("fecha")),
                        rs.getString("titulo"),
                        GrupoMuscular.valueOf(rs.getString("grupo")),
                        rs.getInt("duracion"),
                        rs.getBoolean("supero_marca"));

                for (Ejercicio ejercicio : cargarEjercicios(
                        con, "ejercicios_entrenamiento",
                        rs.getLong("id"))) {

                    dato.agregarEjercicio(ejercicio);
                }

                datos.add(dato);
            }
        }

        return datos;
    }

    // ==================================================
    // OBJETIVOS
    // ==================================================

    public static void guardarObjetivos(List<Objetivo> datos)
            throws SQLException {

        try (Connection con = conectar()) {

            con.setAutoCommit(false);

            try (Statement st = con.createStatement();
                 PreparedStatement ps = con.prepareStatement(
                         "INSERT INTO objetivos "
                         + "(descripcion, tipo, valor_inicial, valor_objetivo, "
                         + "fecha_limite, valor_actual, estado) "
                         + "VALUES (?, ?, ?, ?, ?, ?, ?)")) {

                st.executeUpdate("DELETE FROM objetivos");

                for (Objetivo dato : datos) {

                    ps.setString(1, dato.getDescripcion());
                    ps.setString(2, dato.getTipo());
                    ps.setDouble(3, dato.getValorInicial());
                    ps.setDouble(4, dato.getValorObjetivo());
                    ps.setString(5, dato.getFechaLimite().toString());
                    ps.setDouble(6, dato.getValorActual());
                    ps.setString(7, dato.getEstado().name());

                    ps.executeUpdate();
                }

                con.commit();

            } catch (SQLException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        }
    }

    public static List<Objetivo> cargarObjetivos()
            throws SQLException {

        List<Objetivo> datos = new ArrayList<>();

        try (Connection con = conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                     "SELECT * FROM objetivos ORDER BY id")) {

            while (rs.next()) {

                Objetivo dato = new Objetivo(
                        rs.getString("descripcion"),
                        rs.getString("tipo"),
                        rs.getDouble("valor_inicial"),
                        rs.getDouble("valor_objetivo"),
                        LocalDate.parse(rs.getString("fecha_limite")));

                dato.setValorActual(rs.getDouble("valor_actual"));

                dato.setEstado(
                        EstadoObjetivo.valueOf(rs.getString("estado")));

                datos.add(dato);
            }
        }

        return datos;
    }

    // ==================================================
    // REGISTROS DE PESO
    // ==================================================

    public static void guardarRegistrosPeso(List<RegistroPeso> datos)
            throws SQLException {

        try (Connection con = conectar()) {

            con.setAutoCommit(false);

            try (Statement st = con.createStatement();
                 PreparedStatement ps = con.prepareStatement(
                         "INSERT INTO registros_peso (fecha, peso, grasa) "
                         + "VALUES (?, ?, ?)")) {

                st.executeUpdate("DELETE FROM registros_peso");

                for (RegistroPeso dato : datos) {

                    ps.setString(1, dato.getFecha().toString());
                    ps.setDouble(2, dato.getPesoCorporal());
                    ps.setDouble(3, dato.getPorcentajeGrasa());

                    ps.executeUpdate();
                }

                con.commit();

            } catch (SQLException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        }
    }

    public static List<RegistroPeso> cargarRegistrosPeso()
            throws SQLException {

        List<RegistroPeso> datos = new ArrayList<>();

        try (Connection con = conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                     "SELECT * FROM registros_peso ORDER BY id")) {

            while (rs.next()) {

                RegistroPeso dato = new RegistroPeso(
                        LocalDate.parse(rs.getString("fecha")),
                        rs.getDouble("peso"),
                        rs.getDouble("grasa"));

                // Recuperar el identificador de SQLite
                dato.setId(rs.getLong("id"));

                datos.add(dato);
            }
        }

        return datos;
    }
    
    // Añadir una nueva medición a la base de datos
    public static void insertarRegistroPeso(RegistroPeso dato)
            throws SQLException {

        String sql = "INSERT INTO registros_peso "
                + "(fecha, peso, grasa) VALUES (?, ?, ?)";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Introducir los datos de la medición
            ps.setString(1, dato.getFecha().toString());
            ps.setDouble(2, dato.getPesoCorporal());
            ps.setDouble(3, dato.getPorcentajeGrasa());

            // Insertar la medición
            ps.executeUpdate();

            // Recuperar el identificador generado por SQLite
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(
                         "SELECT last_insert_rowid()")) {

                if (rs.next()) {
                    dato.setId(rs.getLong(1));
                }
            }
        }
    }
    
    // Eliminar una medición mediante su identificador
    public static void eliminarRegistroPeso(long id)
            throws SQLException {

        String sql = "DELETE FROM registros_peso WHERE id = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Identificar la medición que queremos eliminar
            ps.setLong(1, id);

            // Ejecutar la eliminación
            int filasEliminadas = ps.executeUpdate();

            // Comprobar que la medición existía
            if (filasEliminadas == 0) {
                throw new SQLException(
                    "No se ha encontrado la medición seleccionada."
                );
            }
        }
    }
    
    // Migrar las mediciones del CSV a SQLite una sola vez
    public static void migrarRegistrosPeso(List<RegistroPeso> datos)
            throws SQLException {

        try (Connection con = conectar()) {

            con.setAutoCommit(false);

            try (PreparedStatement control = con.prepareStatement(
                    "INSERT OR IGNORE INTO migraciones (nombre) VALUES (?)");

                 PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO registros_peso (fecha, peso, grasa) "
                    + "VALUES (?, ?, ?)")) {

                control.setString(1, "mediciones_csv");

                // Evitar que los datos se importen varias veces
                if (control.executeUpdate() == 0) {
                    con.commit();
                    return;
                }

                // Guardar las mediciones antiguas en SQLite
                for (RegistroPeso dato : datos) {

                    ps.setString(1, dato.getFecha().toString());
                    ps.setDouble(2, dato.getPesoCorporal());
                    ps.setDouble(3, dato.getPorcentajeGrasa());

                    ps.executeUpdate();
                }

                // Confirmar los cambios
                con.commit();

            } catch (SQLException | RuntimeException e) {

                // Deshacer los cambios si ocurre algún error
                con.rollback();
                throw e;
            }
        }
    }

    // ==================================================
    // EJERCICIOS
    // ==================================================

    private static void guardarEjercicios(
            Connection con, String tabla, long id,
            List<Ejercicio> ejercicios) throws SQLException {

        String sql = "INSERT INTO " + tabla
                + " (padre_id, nombre, grupo, series, repeticiones, peso, completado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            for (Ejercicio e : ejercicios) {

                ps.setLong(1, id);
                ps.setString(2, e.getNombre());
                ps.setString(3, e.getGrupoMuscular().name());
                ps.setInt(4, e.getSeries());
                ps.setInt(5, e.getRepeticiones());
                ps.setDouble(6, e.getPesoKg());
                ps.setBoolean(7, e.isCompletado());

                ps.executeUpdate();
            }
        }
    }

    private static List<Ejercicio> cargarEjercicios(
            Connection con, String tabla, long id)
            throws SQLException {

        List<Ejercicio> ejercicios = new ArrayList<>();

        String sql = "SELECT * FROM " + tabla
                + " WHERE padre_id = ? ORDER BY id";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Ejercicio e = new Ejercicio(
                            rs.getString("nombre"),
                            GrupoMuscular.valueOf(rs.getString("grupo")),
                            rs.getInt("series"),
                            rs.getInt("repeticiones"),
                            rs.getDouble("peso"));

                    e.setCompletado(rs.getBoolean("completado"));

                    ejercicios.add(e);
                }
            }
        }

        return ejercicios;
    }
}