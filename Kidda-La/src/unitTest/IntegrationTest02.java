package unitTest;

import action.CustomerSearchAction;

//結合番号3 CustomerSearchAction → CustomerSearchDBAccess ドライバクラス
public class IntegrationTest02 {

	public static void main(String[] args) {
		CustomerSearchAction action = new CustomerSearchAction();
		try {
			// ===== 1/1 項番1 =====
			// CustomerSearchAction → CustomerSearchDBAccess
			// 合格基準：CustomerSearchDBAccessクラス名を解決できる
			System.out.println("項番1: CustomerSearchDBAccessクラス名を解決できる → OK");

			// ===== 1/1 項番2 =====
			// 合格基準：searchCustomerByTel()メソッドを使用できる
			System.out.println("----------------------------");
			String[][] result1 = action.execute(new String[] {"09012345678", ""});
			System.out.println("項番2: searchCustomerByTel() → 件数: " + result1.length);

			// ===== 1/1 項番3 =====
			// 合格基準：searchCustomerByKana()を使用できる
			System.out.println("----------------------------");
			String[][] result2 = action.execute(new String[] {"", "タナカ"});
			System.out.println("項番3: searchCustomerByKana() → 件数: " + result2.length);

			// ===== 1/1 項番4 =====
			// 合格基準：searchCustomer()を使用できる
			System.out.println("----------------------------");
			String[][] result3 = action.execute(new String[] {"09012345678", "タナカ"});
			System.out.println("項番4: searchCustomer() → 件数: " + result3.length);

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
		}
	}
}
