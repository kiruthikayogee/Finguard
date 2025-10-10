package com.finguard.app.config;

import org.h2.tools.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.sql.SQLException;

@Configuration
public class H2ServerConfig {

    @Bean(destroyMethod = "stop")
    public Server h2TcpServer() throws SQLException {
        int port = 9092; // Start with default port
        Server server = null;
        while (port < 9100) { // Try up to 9099
            try {
                server = Server.createTcpServer("-tcp", "-tcpAllowOthers", "-tcpPort", String.valueOf(port));
                server.start();
                System.out.println("H2 TCP server started on port " + port);
                return server;
            } catch (SQLException e) {
                if (e.getErrorCode() == 90061 && e.getMessage().contains("Address already in use")) {
                    System.out.println("Port " + port + " already in use, trying next port...");
                    port++;
                } else {
                    throw e;
                }
            }
        }
        throw new SQLException("Could not start H2 TCP server on any port from 9092 to 9099.");
    }
}


