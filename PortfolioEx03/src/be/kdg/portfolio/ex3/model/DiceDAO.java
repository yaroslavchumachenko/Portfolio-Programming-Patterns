package be.kdg.portfolio.ex3.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DiceDAO {
    public void recreateDiceTable() throws SQLException {
        Connection connection = DriverManager.getConnection("jdbc:hsqldb:file:db/ThrowsArchive", "sa", "");
        Statement statement = connection.createStatement();
        statement.executeUpdate("""
            DROP TABLE IF EXISTS throws;
            CREATE TABLE IF NOT EXISTS throws (
                throw_id INTEGER GENERATED ALWAYS AS IDENTITY (START WITH 1 INCREMENT BY 1) PRIMARY KEY,
                throw_result INTEGER,
                minimum_value INTEGER,
                maximum_value INTEGER )
        """);
        statement.executeUpdate("""
            DROP TABLE IF EXISTS RESULTS;
            CREATE TABLE IF NOT EXISTS RESULTS (
                dice_id INTEGER GENERATED ALWAYS AS IDENTITY (START WITH 1 INCREMENT BY 1) PRIMARY KEY,
                minimum INTEGER,
                maximum INTEGER,
                value INTEGER )
        """);

        statement.close(); connection.close();
    }

    /*List<int[]> getResults() throws SQLException{
        List<int[]> results = new ArrayList<>();
        Connection connection = DriverManager.getConnection("jdbc:hsqldb:file:db/ThrowsArchive", "sa", "");
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("""
            SELECT (maximum_value - minimum_value) as throw_range,
                (throw_result - minimum_value + 1) as throw_result_normalised
            FROM THROWS
            ORDER BY 1, 2;
        """);
        statement.close(); connection.close();

        while (resultSet.next()){ // returning normalised throw range and throw result
            results.add(new int[]{
                    resultSet.getInt(1),
                    resultSet.getInt(2)
            });
        }
        return results;
    }*/

    void addThrow(int minimum_value, int maximum_value, int throw_result) throws SQLException {
        Connection connection = DriverManager.getConnection("jdbc:hsqldb:file:db/ThrowsArchive", "sa", "");
        Statement statement = connection.createStatement();
        statement.executeUpdate("""
            INSERT INTO THROWS(THROW_RESULT, MINIMUM_VALUE, MAXIMUM_VALUE)
            VALUES(""" + throw_result + ", " + minimum_value + ", " + maximum_value + ");"
        );
        statement.executeUpdate("""
            INSERT INTO RESULTS(MINIMUM, MAXIMUM, VALUE)
            VALUES(""" + minimum_value + ", " + maximum_value + ", " + throw_result + ");"
        );
        statement.close(); connection.close();
    }
}