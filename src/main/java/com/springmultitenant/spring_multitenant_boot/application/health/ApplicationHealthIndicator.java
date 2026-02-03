package com.springmultitenant.spring_multitenant_boot.application.health;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Component("ApplicationHealth")
public class ApplicationHealthIndicator implements HealthIndicator {
    private static final Logger logger = Logger.getLogger(ApplicationHealthIndicator.class.getName());
    private final JdbcTemplate jdbcTemplate;

    public ApplicationHealthIndicator(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    @Override
    public Health health() {
        try {
            logger.fine("Iniciando health check de la aplicación");

            // Verificación conexión a la BD
            verifyDatabaseConnection();

            // Verificación tabla principal "workspace" existe
            verifyMainTableExists();

            logger.info("Health check completado exitosamente - Status: UP");

            return Health.up()
                    .withDetail("database", "Base de datos conectada")
                    .withDetail("tables", "Tabla principal 'workspace' verificada")
                    .withDetail("timestamp", System.currentTimeMillis())
                    .build();
        } catch (Exception e) {
            logger.severe("Health check falló - Status: DOWN: " + e.getMessage());

            return Health.down()
                    .withDetail("error", e.getMessage())
                    .withDetail("timestamp", System.currentTimeMillis())
                    .withException(e)
                    .build();
        }
    }

    private void verifyDatabaseConnection() {
        try {
            Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);

            if (result == null || !result.equals(1)) {
                throw new RuntimeException("BD health check falló");
            }
            logger.fine("Conexión a la BD verificada");
        } catch (Exception e) {
            logger.severe("No se puede conectar a la BD: " + e.getMessage());
            throw new RuntimeException("Database connection failed", e);
        }
    }

    private void verifyMainTableExists() {
        try {
            Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM information_schema.tables WHERE table_name = 'workspace'", Integer.class);

            if (count == null || count == 0) {
                throw new RuntimeException("Tabla 'workspace' no existe");
            }
            logger.fine("Tabla principal 'workspace' existe");
        } catch (Exception e) {
            logger.severe("Tabla principal no encontrada: " + e.getMessage());
            throw new RuntimeException("Main table verification failed", e);
        }
    }
}
