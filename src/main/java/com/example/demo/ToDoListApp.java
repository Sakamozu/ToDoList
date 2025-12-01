package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller //←このクラスはWebのリクエストを処理するクラスとSpringに教えている
public class ToDoListApp {
	//TaskList taskManager = new TaskList();

	private final TaskList taskManager;

	//TaskListをDI(アプリ全体で共有)
	public ToDoListApp(TaskList taskManager) {
		this.taskManager = taskManager;
	}

	@GetMapping("/") 
	public String home(Model model) {
		model.addAttribute("tasks", taskManager.getAll()); //全タスクを渡す
		return "index";
	}

	@PostMapping("/display") 
	public String displayText(@RequestParam String inputText, Model model) { 
		//model.addAttribute("text", inputText);

		Task newTask = new Task(inputText);
		taskManager.addItem(newTask); //TaskListに入力したタスク内容を渡している

		model.addAttribute("tasks", taskManager.getAll());//入力したタスク内容をmodelに渡している
															//全タスクを渡す
		return "redirect:/";
	}

	
	
	@PostMapping("/edit") //1.フォームから送られたinputEditを受け取る
	public String editTask(@RequestParam int index, @RequestParam String newText, Model model) {
		
		taskManager.editorInput(index, newText);
		
		model.addAttribute("tasks", taskManager.getAll());
		System.out.println(newText); //デバッグ用にコンソールに書き出し
		
		return "redirect:/";
	}
	
	

	@PostMapping("/delete")
	public String deleteTask(@RequestParam int index, Model model) {
		
		taskManager.remove(index);
		
		model.addAttribute("tasks", taskManager.getAll()); //tasks属性のtaskManager.getAll()をmodelにaddしてる
		
		return "redirect:/";
	}

}
