//タスクを複数持っていて作成、削除をする
package com.example.demo;

import java.text.SimpleDateFormat;//textの拡張機能
import java.util.ArrayList;

import org.springframework.stereotype.Component;

/**
 * タスクの追加、削除、編集等の機能をまとめているクラス
 * 
 */
@Component //importと@Componentを書くことでTaskListアプリ起動中ずっと使われるようになる
public class TaskList {
	//フィールド
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");//表示させる日付のフォーマットをsdfに代入
	private ArrayList<Task> dataList = new ArrayList<>();//タスク型のArrayList
	

	/**
	 * タスクリストにタスクを追加します。
	 * @param item
	 */
	public void addItem(Task item) {
		this.dataList.add(item);
		System.out.println(item.getLabel() + "をタスクに追加しました。");
	}

	/**
	 * タスクリストのタスクを削除します。
	 * @param number
	 */
	public void remove(int number) {
		dataList.remove(number);
		System.out.println((number + 1) + "をタスクから削除しました。");
	}

	/**
	 * タスクリストのタスクの内容を編集します。
	 * @param indexNumber
	 * @param text
	 */
	public void editorInput(int indexNumber, String text) {
		Task editorText = dataList.get(indexNumber);
		editorText.setLabel(text);

		System.out.println((indexNumber + 1) + "を編集しました。");
	}

	/**
	 * タスクリストを表示する。
	 */
	public void displayTasks() {
		for (Task displayText : dataList) {//拡張for文で変数displayTextに配列の中を代入
			System.out.println(displayText.toString() + " ");
		}

	}

	//タスクを全部返すメソッド
	public ArrayList<Task> getAll() {
		return dataList;
	}
	

}