package com.jdbc;
import java.sql.*;
import java.util.Scanner;

public class ProperWayWithoutSQLInjection {

	static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	static final String URL = "jdbc:mysql://localhost:3306/luminar";
	static final String USER = "root";
	static final String PASSWORD = "mysql";
	static Connection conn = null;
	static PreparedStatement pstmt = null;
	static ResultSet rs = null;

	// ✅ INSERT (Using SET syntax)
	public static void insert(String name, long phone, double salary) {

		try {
			// 🔹 INSERT using SET (MySQL specific syntax)
			String query = "INSERT INTO teachers SET "
					+ "teacher_name=?, teacher_phone=?, teacher_salary=?";
			//String query = "INSERT INTO teachers (teacher_name, teacher_phone,teacher_salary) values (?,?,?)";
			
			pstmt = conn.prepareStatement(query);

			// 🔹 Setting values safely (prevents SQL injection)
			pstmt.setString(1, name);// 1 - position of ?
			pstmt.setLong(2, phone);
			pstmt.setDouble(3, salary);

			int result = pstmt.executeUpdate();

			if (result > 0) {
				System.out.println("Values inserted successfully");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// ✅ VIEW
	public static void view() {

		String query = "SELECT * FROM teachers";

		try {
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();

			// 🔹 Loop through records  1-4 is column position in the result set
			while (rs.next()) {
				System.out.println(rs.getInt(1) + " " + // id  
						rs.getString(2) + " " + // name
						rs.getLong(3) + " " + // phone
						rs.getDouble(4) // salary
				);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// ✅ UPDATE (using SET)
	public static void update(int id, long phone, double salary) {

		String query = "UPDATE teachers SET teacher_phone=?, teacher_salary=? WHERE teacher_id=?";

		try {
			pstmt = conn.prepareStatement(query);

			pstmt.setLong(1, phone);
			pstmt.setDouble(2, salary);
			pstmt.setInt(3, id);

			int result = pstmt.executeUpdate();

			if (result > 0) {
				System.out.println("Record updated successfully");
			} else {
				System.out.println("No record found with given ID");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// ✅ DELETE
	public static void delete(int id) {

		String query = "DELETE FROM teachers WHERE teacher_id=?";
		try {
			pstmt = conn.prepareStatement(query);

			pstmt.setInt(1, id);

			int result = pstmt.executeUpdate();

			if (result > 0) {
				System.out.println("Record deleted successfully");
			} else {
				System.out.println("No record found with given ID");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// ✅ MAIN METHOD (if-else menu)
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {
			Class.forName(DRIVER);
			conn = DriverManager.getConnection(URL, USER, PASSWORD);

			while (true) {

				System.out.println("\n===== MENU =====");
				System.out.println("1. Insert");
				System.out.println("2. View");
				System.out.println("3. Update");
				System.out.println("4. Delete");
				System.out.println("5. Exit");
				System.out.print("Enter choice: ");

				int choice = sc.nextInt();
				sc.nextLine();

				if (choice == 1) {

					System.out.print("Enter Name: ");
					String name = sc.nextLine();

					System.out.print("Enter Phone: ");
					long phone = sc.nextLong();

					System.out.print("Enter Salary: ");
					double salary = sc.nextDouble();

					insert(name, phone, salary);

				} else if (choice == 2) {

					view();

				} else if (choice == 3) {

					System.out.print("Enter ID: ");
					int id = sc.nextInt();

					System.out.print("Enter New Phone: ");
					long phone = sc.nextLong();

					System.out.print("Enter New Salary: ");
					double salary = sc.nextDouble();

					update(id, phone, salary);

				} else if (choice == 4) {

					System.out.print("Enter ID: ");
					int id = sc.nextInt();

					delete(id);

				} else if (choice == 5) {

					System.out.println("Exiting...");
					sc.close();
					break;

				} else {

					System.out.println("Invalid choice!");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}