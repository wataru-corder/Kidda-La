package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.Customer;

/**
 * Customerテーブルに対応するDaoです。<br>
 * 
 * @author Wataru Nakai
 */
public class CustomerSearchDBAccess {

	private final String URL = "jdbc:mysql://localhost:65534/KIDDA_LA";
	private final String USER = "user1";
	private final String PASSWORD = "pass1";

	/**
	 * データベースとの接続を行う
	 * @return con で接続
	 * @throws Exception
	 */
	private Connection createConnection() throws Exception {
		Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
		return con;
	}

	/**
	 * データベースとの接続を切断する
	 * @param con
	 * @throws Exception
	 */
	private void closeConnection(Connection con) throws Exception {
		con.close();
	}

	/**
	 * 電話番号と完全一致するCustomerクラスをリストに追加
	 * @param tel 電話番号
	 * @return	list 顧客情報リスト
	 */
	public ArrayList<Customer> searchCustomerByTel(String tel) throws Exception{
		ArrayList<Customer> list = new ArrayList<>();
		String query = """
						SELECT CUSTID, CUSTNAME, KANA, ADDRESS
						FROM CUSTOMER
						WHERE TEL = ?
					　""";
		try {
			Connection con = createConnection();
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, tel);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Customer customer = new Customer();
				customer.setCustId(rs.getInt("CUSTID"));
				customer.setCustName(rs.getString("CUSTNAME"));
				customer.setKana(rs.getString("KANA"));
				customer.setAddress(rs.getString("ADDRESS"));
				list.add(customer);
			}
			closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	/**
	 * カナを含むCustomerクラスをリストに追加
	 * @param kana カナ
	 * @return list 顧客情報リスト
	 * @throws Exception
	 */
	public ArrayList<Customer> searchCustomerByKana(String kana) throws Exception{
		ArrayList<Customer> list = new ArrayList<>();
		String query = """
						SELECT CUSTID, CUSTNAME, KANA, TEL, ADDRESS
						FROM CUSTOMER
						WHERE KANA LIKE ?
			　			""";
		try {
			Connection con = createConnection();
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, "%" + kana + "%");
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Customer customer = new Customer();
				customer.setCustId(rs.getInt("CUSTID"));
				customer.setCustName(rs.getString("CUSTNAME"));
				customer.setKana(rs.getString("KANA"));
				customer.setTel(rs.getString("TEL"));
				customer.setAddress(rs.getString("ADDRESS"));
				list.add(customer);
			}
			closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	/**
	 * 電話番号と完全一致かつカナを含むCustomerクラスをリストに追加
	 * @param tel 電話番号
	 * @param kana カナ
	 * @return list 顧客情報リスト
	 * @throws Exception
	 */
	public ArrayList<Customer> searchCustomer(String tel, String kana) throws Exception{
		ArrayList<Customer> list = new ArrayList<>();
		String query = """
						SELECT CUSTID, CUSTNAME, KANA, ADDRESS
						FROM CUSTOMER
						WHERE tel = ? AND KANA LIKE ?
			　			""";
		try {
			Connection con = createConnection();
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, tel);
			ps.setString(2, "%" + kana + "%");
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				Customer customer = new Customer();
				customer.setCustId(rs.getInt("CUSTID"));
				customer.setCustName(rs.getString("CUSTNAME"));
				customer.setKana(rs.getString("KANA"));
				customer.setAddress(rs.getString("ADDRESS"));
				list.add(customer);
			}
			closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
}
