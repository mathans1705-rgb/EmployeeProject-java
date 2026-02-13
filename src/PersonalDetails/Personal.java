package PersonalDetails;

import java.sql.*;
import db.DBConnection;

public class Personal {

	Connection con;

	public Personal() throws Exception {
	    con = DBConnection.getConnection();
	}


    public void insert(int id,String name,int age,String city) throws Exception {

        PreparedStatement ps =
            con.prepareStatement("INSERT INTO personal_details VALUES(?,?,?,?)");

        ps.setInt(1,id);
        ps.setString(2,name);
        ps.setInt(3,age);
        ps.setString(4,city);
        ps.executeUpdate();
    }

    public void updateName(int id,String name) throws Exception {
        PreparedStatement ps =
            con.prepareStatement("UPDATE personal_details SET name=? WHERE id=?");
        ps.setString(1,name);
        ps.setInt(2,id);
        ps.executeUpdate();
    }

    public void updateAge(int id,int age) throws Exception {
        PreparedStatement ps =
            con.prepareStatement("UPDATE personal_details SET age=? WHERE id=?");
        ps.setInt(1,age);
        ps.setInt(2,id);
        ps.executeUpdate();
    }

    public void updateCity(int id,String city) throws Exception {
        PreparedStatement ps =
            con.prepareStatement("UPDATE personal_details SET city=? WHERE id=?");
        ps.setString(1,city);
        ps.setInt(2,id);
        ps.executeUpdate();
    }

    public void delete(int id) throws Exception {
        PreparedStatement ps =
            con.prepareStatement("DELETE FROM personal_details WHERE id=?");
        ps.setInt(1,id);
        ps.executeUpdate();
    }

    public void read() throws Exception {
        ResultSet rs =
            con.createStatement().executeQuery("SELECT * FROM personal_details");

        System.out.printf("%-5s %-10s %-5s %-15s\n", "ID", "NAME", "AGE", "CITY");

        while(rs.next()) {
            System.out.printf("%-5d %-10s %-5d %-15s\n",
                rs.getInt(1),
                rs.getString(2),
                rs.getInt(3),
                rs.getString(4));
        }

    }
}
