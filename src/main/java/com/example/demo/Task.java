//タスクの情報の管理、編集
//タスク内容、開始日、期日、チェック
package com.example.demo;

/**
 * タスクの情報を管理するクラス。
 */
public class Task {
	private String label;//タスク内容を入力するときに使う
	

	//コンストラクタ
	public Task(String label) {
		this.label = label;
	}

	//タスク内容入力
	public String getLabel() {
		return label;
	}

	public void setLabel(String updatedLabel) {
		this.label = updatedLabel;
	}

}
