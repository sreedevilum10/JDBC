package com.jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PreparedStatementOne {

	static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	static final String URL = "jdbc:mysql://localhost:3306/luminar_july";
	static final String USER = "root";
	static final String PASS_WORD = "mysql";

	static Connection conn = null;
	static PreparedStatement pstmt = null;
	static ResultSet rs = null;

	// ================= CREATE TABLE =============================
	public static void createVehicleTable() {

		try {
			String query = "create table vehicles(" 
					+ "vehicle_id INT PRIMARY KEY AUTO_INCREMENT,"
					+ "vehicle_make VARCHAR(45) NOT NULL," 
					+ "vehicle_model VARCHAR(45)," 
					+ "vehicle_price double,"
					+ "vehicle_year INT)";

			pstmt = conn.prepareStatement(query);
			pstmt.executeUpdate();
			System.out.println("Table Created Successfully");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// ================= END CREATE TABLE =========================

	// ================= INSERT VEHICLE ===========================
	public static void create(String vMake, String vModel, double vPrice, int vYear) {
		try {
			String query = "INSERT INTO vehicles(vehicle_make, vehicle_model, vehicle_price, vehicle_year)"
							+ "VALUES ('"+vMake+"','"+vModel+"',"+vPrice+","+vYear+")";

			pstmt = conn.prepareStatement(query);
			int result = pstmt.executeUpdate();
			if (result > 0) {
				System.out.println("Vehicle Inserted Successfully");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// ================= END INSERT ================================
	// ================= READ ALL VEHICLES =========================

	public static void readVehicles() {
		try {

			String query = "select * from vehicles";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				System.out.println(rs.getInt(1) + " " 
								 + rs.getString(2) + " " 
						         + rs.getString(3) + " " 
								 + rs.getDouble(4)+" "
						         + rs.getInt(5));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// ================= END READ ==================================

	// ================= RETRIEVE ONE VEHICLE =====================
	public static void retrieve(int vehicleId) {
		try {
			String query = "select * from vehicles where vehicle_id = " + vehicleId;
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				System.out.println(rs.getInt(1) 
								+ " " + rs.getString(2) 
								+ " " + rs.getString(3) 
								+ " " + rs.getDouble(4)
								+ " " + rs.getInt(5));
			} else {

				System.out.println("Vehicle Not Found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// ================= END RETRIEVE ==============================

	// ================= UPDATE VEHICLE ===========================
	public static void update(int vehicleId, String vMake, String vModel, double vPrice, int vYear) {
		try {

			String query = "update vehicles set " + "vehicle_make = '" + vMake + "', " + "vehicle_model = '" + vModel
					+ "', " + "vehicle_price = '" + vPrice + "', " + "vehicle_year = '" + vYear + "' "
					+ "where vehicle_id = " + vehicleId;

			pstmt = conn.prepareStatement(query);

			int result = pstmt.executeUpdate();

			if (result > 0) {
				System.out.println("Vehicle Updated Successfully");
			} else {
				System.out.println("Vehicle Not Found");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// ================= END UPDATE ================================

	// ================= DELETE VEHICLE =============================
	public static void delete(int vehicleId) {
		try {

			String query = "delete from vehicles " + "where vehicle_id = " + vehicleId;
			
			pstmt = conn.prepareStatement(query);
			int result = pstmt.executeUpdate();
			
			if (result > 0) {
				System.out.println("Vehicle Deleted Successfully");
			} else {
				System.out.println("Vehicle Not Found");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// ================= END DELETE ================================

	// ================= MAIN METHOD ==============================

	public static void main(String[] args) {
		try {
			// LOAD DRIVER
			Class.forName(DRIVER);
			
			// CREATE CONNECTION
			conn = DriverManager.getConnection(URL, USER, PASS_WORD);
			System.out.println("Database Connected Successfully");
			
			
			//CREATE TABLE
			 createVehicleTable();

			// INSERT VALUES
			create("Maruti", "Swift Dzire", 1200000, 2025);
			create("Toyota", "Fortuner", 3500000, 2024);
			create("Hyundai", "Creta", 1800000, 2025);

			//READ ALL VEHICLES
			readVehicles();

			//RETRIEVE ONE VEHICLE
			retrieve(1);

			//UPDATE VEHICLE
		    //update(2, "Maruti", "Victoris", 1500000, 2026);
		   
			//DELETE VEHICLE
			//delete(4);
			//RETRIEVE updated VEHICLE
			//readVehicles();

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
}