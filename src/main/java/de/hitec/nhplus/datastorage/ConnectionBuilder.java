package de.hitec.nhplus.datastorage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.sqlite.SQLiteConfig;

public class ConnectionBuilder {

    private static final Logger LOGGER = Logger.getLogger(ConnectionBuilder.class.getName());

    private static final String DB_NAME = "nursingHome.db";
    private static final String URL = "jdbc:sqlite:db/" + DB_NAME;

    private static ConnectionBuilder instance;
    private Connection connection;

    private ConnectionBuilder() {
        try {
            SQLiteConfig configuration = new SQLiteConfig();
            configuration.enforceForeignKeys(true);
            this.connection = DriverManager.getConnection(URL, configuration.toProperties());
        } catch (SQLException exception) {
            LOGGER.log(Level.SEVERE, "Verbindung zur Datenbank konnte nicht aufgebaut werden!", exception);
        }
    }

    public static synchronized ConnectionBuilder getInstance() {
        if (instance == null) {
            instance = new ConnectionBuilder();
        }
        return instance;
    }

    public Connection getConnection() {
        if (connection == null) {
            throw new IllegalStateException("Keine Datenbankverbindung verfügbar.");
        }
        return connection;
    }

    public synchronized void closeConnection() {
        try {
            if (connection != null) {
                connection.close();
                connection = null;
                instance = null;
            }
        } catch (SQLException exception) {
            LOGGER.log(Level.SEVERE, "Verbindung zur Datenbank konnte nicht geschlossen werden!", exception);
        }
    }
}
