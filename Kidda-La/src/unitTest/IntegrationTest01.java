package unitTest;

import java.util.ArrayList;

import dao.CustomerSearchDBAccess;
import model.Customer;

//結合番号2 CustomerSearchDBAccess → Customer ドライバクラス
public class IntegrationTest01 {

	public static void main(String[] args) {
		CustomerSearchDBAccess dao = new CustomerSearchDBAccess();
		try {
			// ===== 1/2 項番1 =====
			// CustomerSearchDBAccess → Customer
			// 合格基準：Customerクラス名を解決できる
			ArrayList<Customer> list = dao.searchCustomerByTel("09012345678");
			System.out.println("項番1: Customerクラス名を解決できる → OK");

			// ===== 1/2 項番2 =====
			// 合格基準：getCustId()を使用できる
			System.out.println("----------------------------");
			System.out.println("項番2: getCustId() → " + list.get(0).getCustId());

			// ===== 1/2 項番3 =====
			// 合格基準：getCustName()を使用できる
			System.out.println("----------------------------");
			System.out.println("項番3: getCustName() → " + list.get(0).getCustName());

			// ===== 1/2 項番4 =====
			// 合格基準：getKana()を使用できる
			System.out.println("----------------------------");
			System.out.println("項番4: getKana() → " + list.get(0).getKana());

			// ===== 2/2 項番1 =====
			// 合格基準：getTel()を使用できる
			System.out.println("----------------------------");
			System.out.println("項番5: getTel() → " + list.get(0).getTel());

			// ===== 2/2 項番2 =====
			// 合格基準：getAddress()を使用できる
			System.out.println("----------------------------");
			System.out.println("項番6: getAddress() → " + list.get(0).getAddress());

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
		}
	}
}
