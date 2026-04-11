package unitTest;

import java.util.ArrayList;

import dao.CustomerSearchDBAccess;
import model.Customer;

//単体番号2 CustomerSearchDBAccess ドライバクラス
public class UnitTest_OrderControl02 {

	public static void main(String[] args) {
		CustomerSearchDBAccess dao = new CustomerSearchDBAccess();
		try {
			// ===== 1/6 searchCustomerByTel 項番1 =====
			// 【正常系】引数("09012345678")を指定する。
			ArrayList<Customer> list1 = dao.searchCustomerByTel("09012345678");
			System.out.println(list1.size());
			System.out.println(list1.get(0).getCustId());

			// ===== 1/6 searchCustomerByTel 項番2 =====
			// 【正常系】引数("00000000000")を指定する。※存在しない電話番号
			System.out.println("----------------------------");
			ArrayList<Customer> list2 = dao.searchCustomerByTel("00000000000");
			System.out.println(list2.size());

			// ===== 1/6 searchCustomerByTel 項番3 =====
			// 【異常系】引数(null)を指定する。
			System.out.println("----------------------------");
			ArrayList<Customer> list3 = dao.searchCustomerByTel(null);
			System.out.println(list3.size());

			// ===== 2/6 searchCustomerByTel 項番4 =====
			// 【異常系】引数("")を指定する。
			System.out.println("----------------------------");
			ArrayList<Customer> list4 = dao.searchCustomerByTel("");
			System.out.println(list4.size());

			// ===== 3/6 searchCustomerByKana 項番1 =====
			// 【正常系】引数("タナカタロウ")を指定する。
			System.out.println("----------------------------");
			ArrayList<Customer> list5 = dao.searchCustomerByKana("タナカタロウ");
			System.out.println(list5.size());
			System.out.println(list5.get(0).getCustId());

			// ===== 3/6 searchCustomerByKana 項番2 =====
			// 【正常系】引数("ヤマモトユウスケ")を指定する。※存在しないカナ
			System.out.println("----------------------------");
			ArrayList<Customer> list6 = dao.searchCustomerByKana("ヤマモトユウスケ");
			System.out.println(list6.size());

			// ===== 3/6 searchCustomerByKana 項番3 =====
			// 【異常系】引数(null)を指定する。
			System.out.println("----------------------------");
			ArrayList<Customer> list7 = dao.searchCustomerByKana(null);
			System.out.println(list7.size());

			// ===== 4/6 searchCustomerByKana 項番4 =====
			// 【異常系】引数("")を指定する。→ 全件返却
			System.out.println("----------------------------");
			ArrayList<Customer> list8 = dao.searchCustomerByKana("");
			System.out.println(list8.size());

			// ===== 5/6 searchCustomer 項番1 =====
			// 【正常系】引数("09012345678", "タナカタロウ")を指定する。
			System.out.println("----------------------------");
			ArrayList<Customer> list9 = dao.searchCustomer("09012345678", "タナカタロウ");
			System.out.println(list9.size());
			System.out.println(list9.get(0).getCustId());

			// ===== 5/6 searchCustomer 項番2 =====
			// 【正常系】引数("00000000000", "ヤマモトユウスケ")を指定する。
			System.out.println("----------------------------");
			ArrayList<Customer> list10 = dao.searchCustomer("00000000000", "ヤマモトユウスケ");
			System.out.println(list10.size());

			// ===== 5/6 searchCustomer 項番3 =====
			// 【正常系】引数("09012345678", "ヤマモトユウスケ")を指定する。※電話番号のみ一致
			System.out.println("----------------------------");
			ArrayList<Customer> list11 = dao.searchCustomer("09012345678", "ヤマモトユウスケ");
			System.out.println(list11.size());

			// ===== 6/6 searchCustomer 項番4 =====
			// 【正常系】引数("00000000000", "タナカタロウ")を指定する。※カナのみ一致
			System.out.println("----------------------------");
			ArrayList<Customer> list12 = dao.searchCustomer("00000000000", "タナカタロウ");
			System.out.println(list12.size());

			// ===== 6/6 searchCustomer 項番5 =====
			// 【異常系】引数(null, null)を指定する。
			System.out.println("----------------------------");
			ArrayList<Customer> list13 = dao.searchCustomer(null, null);
			System.out.println(list13.size());

			// ===== 6/6 searchCustomer 項番6 =====
			// 【異常系】引数("", "")を指定する。
			System.out.println("----------------------------");
			ArrayList<Customer> list14 = dao.searchCustomer("", "");
			System.out.println(list14.size());

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
		}
	}
}