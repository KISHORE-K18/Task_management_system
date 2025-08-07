package TaskManagementSystem;

import java.util.*;
public class Main {
		public static void main(String[] args)
		{
			System.out.println("Welcome to task management");
			boolean isrunner=true;
			Scanner sc=new Scanner(System.in);
			Taskmanager manager=new Taskmanager();
			while(isrunner)
			{
				System.out.println("Enter 1 to add task");
				System.out.println("Enter 2 to view all task");
				System.out.println("Enter 3 to view task by priority");
				System.out.println("Enter 4 to view task by categories");
				System.out.println("Enter 5 to exit");
				int var=sc.nextInt();
				switch(var)
				{
					case 1:
						manager.Addtask();
						break;
					case 2:	
						manager.viewTask();
						//System.out.println("task view");
						break;
					case 3:
						manager.viewPriority();
						break;
					case 4:
						manager.viewCategories();
						break;
					case 5:	
						System.out.println("exited");
						isrunner=false;
						break;
				}
			}
		}
}
