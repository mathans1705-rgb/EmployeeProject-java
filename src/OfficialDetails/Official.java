package OfficialDetails;

import java.sql.*;
import db.DBConnection;

public class Official {

	Connection con;

	public Official() throws Exception {
	    con = DBConnection.getConnection();
	}


    public void insert(int id,String name,String desig,double exp,double salary) throws Exception {

        PreparedStatement ps =
            con.prepareStatement("INSERT INTO official_details VALUES(?,?,?,?,?)");

        ps.setInt(1,id);
        ps.setString(2,name);
        ps.setString(3,desig);
        ps.setDouble(4,exp);
        ps.setDouble(5,salary);
        ps.executeUpdate();
    }

    public void updateName(int id,String name) throws Exception {
        PreparedStatement ps =
            con.prepareStatement("UPDATE official_details SET name=? WHERE id=?");
        ps.setString(1,name);
        ps.setInt(2,id);
        ps.executeUpdate();
    }

    public void updateDesignation(int id,String desig) throws Exception {
        PreparedStatement ps =
            con.prepareStatement("UPDATE official_details SET designation=? WHERE id=?");
        ps.setString(1,desig);
        ps.setInt(2,id);
        ps.executeUpdate();
    }

    public void updateExperience(int id,double exp) throws Exception {
        PreparedStatement ps =
            con.prepareStatement("UPDATE official_details SET experience=? WHERE id=?");
        ps.setDouble(1,exp);
        ps.setInt(2,id);
        ps.executeUpdate();
    }

    public void updateSalary(int id,double sal) throws Exception {
        PreparedStatement ps =
            con.prepareStatement("UPDATE official_details SET salary=? WHERE id=?");
        ps.setDouble(1,sal);
        ps.setInt(2,id);
        ps.executeUpdate();
    }

    public void delete(int id) throws Exception {
        PreparedStatement ps =
            con.prepareStatement("DELETE FROM official_details WHERE id=?");
        ps.setInt(1,id);
        ps.executeUpdate();
    }

    public void read() throws Exception {
        ResultSet rs =
            con.createStatement().executeQuery("SELECT * FROM official_details");

        System.out.printf("%-5s %-10s %-15s %-10s %-10s\n",
                "ID", "NAME", "DESIGNATION", "EXP", "SALARY");

        while(rs.next()) {
            System.out.printf("%-5d %-10s %-15s %-10.2f %-10.2f\n",
                rs.getInt(1),
                rs.getString(2),
                rs.getString(3),
                rs.getDouble(4),
                rs.getDouble(5));
        

        }
    }
}
