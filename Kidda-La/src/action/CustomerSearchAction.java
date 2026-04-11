package action;

import java.util.ArrayList;

import dao.CustomerSearchDBAccess;
import model.Customer;
import model.OrderControlUtility;

/**
 * 顧客検索用のアクションクラス。<br>
 * 
 * @author Wataru Nakai
 */
public class CustomerSearchAction {

	/**
	 * 一致する電話番号またはカナに該当する顧客情報を返却します。
	 * @param data [0]電話番号、[1]カナ 
	 * @return 顧客情報
	 */
	public String[][] execute(String[] data) {
		data[0] = data[0].replace(" ", "").replace("　", "");
		data[1] = data[1].replace(" ", "").replace("　", "");

		CustomerSearchDBAccess dao = new CustomerSearchDBAccess();
		ArrayList<Customer> list = new ArrayList<>();

		try {
			if (!data[0].equals("") && data[1].equals("")) {
				list = dao.searchCustomerByTel(data[0]);
			} else if (data[0].equals("") && !data[1].equals("")) {
				list = dao.searchCustomerByKana(data[1]);
			} else {
				list = dao.searchCustomer(data[0], data[1]);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		String[][] tableData = OrderControlUtility.customerToArray(list);

		return tableData;
	}
}
