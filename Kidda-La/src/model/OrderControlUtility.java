package model;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * 
 */
public class OrderControlUtility {

	/**
	 * 検索結果表示用データを返却する。
	 * 
	 * @param list 顧客情報
	 * @return tableData 検索結果用データ
	 */
	public static String[][] customerToArray(ArrayList<Customer> list) {

		// listを二次元配列に詰め替える
		String[][] tableData = new String[list.size()][];
		for (int i = 0; i < list.size(); i++) {
			Customer customer = list.get(i);
			tableData[i] = new String[] {
					// ID
					String.valueOf(customer.getCustId()),
					// 氏名
					customer.getCustName(),
					// カナ
					customer.getKana(),
					// 住所
					customer.getAddress()
			};
		}
		return tableData;
	}

	/**
	 * 商品情報表示用データを返却する。
	 * @param list 商品情報リスト
	 * @return tableData 商品情報表示用データ
	 */
	public static String[][] itemToArray(ArrayList<Item> list) {

		String[][] tableData = new String[list.size()][];

		for (int i = 0; i < list.size(); i++) {
			Item item = list.get(i);
			tableData[i] = new String[] {
					// ID
					String.valueOf(item.getItemId()),
					// 商品名
					item.getItemName(),
					// 値段
					String.valueOf(item.getPrice())
			};
		}

		return tableData;

	}

	/**
	 * 注文明細情報表示用データを返却する。
	 * @param list 注文明細情報リスト
	 * @return tabelData 注文明細情報表示用データ
	 */
	public static String[][] orderToArray(ArrayList<OrderDetail> list) {

		String[][] tableData = new String[list.size()][];

		for (int i = 0; i < list.size(); i++) {
			OrderDetail orderDetail = list.get(i);
			tableData[i] = new String[] {
					// 注文ID
					String.valueOf(orderDetail.getOrderId()),
					// 商品ID
					String.valueOf(orderDetail.getItemId()),
					// 商品名
					orderDetail.getItemName(),
					// 個数
					String.valueOf(orderDetail.getQuantity()),
					// 値段
					String.valueOf(orderDetail.getPrice())
			};
		}
		return tableData;
	}

	/**
	 * 現在日付を生成して返却する。
	 * @return today 今日の日付を返却する。（形式：yyyy-mm-dd)
	 */
	public static String getDate() {

		String today = LocalDate.now().toString();

		return today;

	}
}
