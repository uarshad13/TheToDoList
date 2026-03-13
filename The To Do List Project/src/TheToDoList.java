/**
 * 
 */

/**
 * @author uroojarshad
 *
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TheToDoList {

	/**
	 * @param args
	 */
	JFrame frame;
	DefaultListModel<String> listModel;
	JList<String> taskList;
	JTextField taskInput;
	JButton addButton, deleteButton;
	
	public TheToDoList() {
		frame = new JFrame("My Tasks");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(350, 450);
		frame.setLayout(new BorderLayout(10, 10));
		
		//Top Panel -- Adding Tasks
		JPanel inputPanel =  new JPanel();
		taskInput = new JTextField(15);
		addButton = new JButton("Add");
		inputPanel.add(taskInput);
		inputPanel.add(addButton);
		
		//Center -- The List with a ScrollPane
		listModel = new DefaultListModel<>();
		taskList = new JList<>(listModel);
		JScrollPane scrollPane = new JScrollPane(taskList);
		
		//Bottom -- Deleting Tasks
		deleteButton = new JButton("Remove Selected Task");
		
		//Add components to the frame
		frame.add(inputPanel, BorderLayout.NORTH);
		frame.add(scrollPane, BorderLayout.CENTER);
		frame.add(deleteButton, BorderLayout.SOUTH);
		
		//Action Listeners
		addButton.addActionListener(e -> addTask());
		deleteButton.addActionListener(e -> removeTask());
		
		frame.setVisible(true);
		
		
	}
	private void addTask() {
		String task = taskInput.getText().trim();
		if(!task.isEmpty()) {
			listModel.addElement(task); //adds to the data model
			taskInput.setText(""); //clears the input field
		}
	}
	private void removeTask() {
		int selectedIndex = taskList.getSelectedIndex();
		if (selectedIndex != -1) {
			listModel.remove(selectedIndex); //removes from the data model
		} else {
			JOptionPane.showMessageDialog(frame, "Please select a task to delete.");
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new TheToDoList();

	}

}



































