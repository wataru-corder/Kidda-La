package unitTest;

import action.CustomerSearchAction;

//結合番号4 CustomerSearchAction → Customer ドライバクラス
public class IntegrationTest03 {

	public static void main(String[] args) {
		CustomerSearchAction action = new CustomerSearchAction();
		try {
			// ===== 1/2 項番1 =====
			// CustomerSearchAction → Customer
			// 合格基準：Customerクラス名を解決できる
			String[][] result = action.execute(new String[] {"09012345678", ""});
			System.out.println("項番1: Customerクラス名を解決できる → OK");

			// ===== 1/2 項番2 =====
			// 合格基準：getCustId()メソッドを使用できる
			System.out.println("----------------------------");
			System.out.println("項番2: getCustId() → " + result[0][0]);

			// ===== 1/2 項番3 =====
			// 合格基準：getCustName()を使用できる
			System.out.println("----------------------------");
			System.out.println("項番3: getCustName() → " + result[0][1]);

			// ===== 1/2 項番4 =====
			// 合格基準：getKana()を使用できる
			System.out.println("----------------------------");
			System.out.println("項番4: getKana() → " + result[0][2]);

			// ===== 2/2 項番1 =====
			// 合格基準：getTel()メソッドを使用できる
			System.out.println("----------------------------");
			System.out.println("項番5: getTel() → テスト失敗（executeの戻り値にTELが含まれない場合あり）");

			// ===== 2/2 項番2 =====
			// 合格基準：getAddress()メソッドを使用できる
			System.out.println("----------------------------");
			System.out.println("項番6: getAddress() → " + result[0][3]);

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
		}
	}
}
