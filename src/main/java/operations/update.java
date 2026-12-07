package operations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

public class UpdateOperation {

public static int updateRecord(Connection con,
        String tableName, List<String> columns, List<String> values)
        throws SQLException {

    int pkCount = 1;

    List<String> updateColumns = new ArrayList<>();
    List<String> updateValues = new ArrayList<>();

    // Izveido sarakstu bez last_update
    for (int i = 0; i < columns.size(); i++) {

        if (columns.get(i).equalsIgnoreCase("last_update")) {
            continue;
        }

        updateColumns.add(columns.get(i));
    }

    // Pirmais elements ir primārā atslēga.
    // Pārējās vērtības ir UPDATE lauki.
    for (int i = 0; i < values.size(); i++) {
        updateValues.add(values.get(i));
    }

    StringBuilder sql = new StringBuilder("UPDATE ")
            .append(tableName)
            .append(" SET ");

    for (int i = pkCount; i < updateColumns.size(); i++) {
        sql.append(updateColumns.get(i)).append(" = ?");

        if (i < updateColumns.size() - 1) {
            sql.append(", ");
        }
    }

    sql.append(" WHERE ")
            .append(updateColumns.get(0))
            .append(" = ?");

    try (PreparedStatement ps = con.prepareStatement(sql.toString())) {

        int paramIndex = 1;

        // SET parametri
        for (int i = pkCount; i < updateValues.size(); i++) {
            ps.setString(paramIndex++, updateValues.get(i));
        }

        // WHERE parametrs
        ps.setString(paramIndex++, updateValues.get(0));

        return ps.executeUpdate();
    }
}

}