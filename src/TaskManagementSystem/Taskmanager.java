package TaskManagementSystem;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class Taskmanager {
		Map<Integer,Task> tasks=new HashMap<>();
		int idCounter=0;
		Scanner sc=new Scanner(System.in);
		public void Addtask()
		{
			sc.nextLine();
			System.out.println("Enter taskname:");
			String taskname=sc.nextLine();
			System.out.println("Enter taskDescription:");
			String taskDescription=sc.nextLine();
			Date dueDate=null;
			while(dueDate==null)
			{
				dueDate=getdate();
			}
			Priority priority=getpriority();	
			Set<String> categories=getcategories();
			tasks.put(++idCounter, new Task(idCounter,taskname,taskDescription,dueDate,priority,categories));
			System.out.println("task added successfully");
		}
		public void viewTask()
		{
			for(int id:tasks.keySet())
			{
				System.out.println("Task ID: "+id+" | "+"TaskName:" +tasks.get(id).getTaskname());
				System.out.println("TaskDescription : "+tasks.get(id).getTaskDescription());
				System.out.println("DueDate:"+datetostring(tasks.get(id).getdueDate()));
				System.out.println("Categories: "+ formatcategories(tasks.get(id).getcategories()));
			} 
		}
		public String formatcategories(Set<String> set)
		{
			if(set.size()>1)
			return String.join(",", set);
			else 
			{
				for(String val:set)
				{
					return val;
				}
			}
			return "";
			 	
		}
		public Set<String> getcategories()
		{
			System.out.print("Enter categories[comma seperated]");	
			String input=sc.next();
			Set<String> categories =new HashSet<>();
			if(input.indexOf(",")!=-1)
			{
			String[] arr=input.split(",");
			for(String ans:arr)
			{
				if(!ans.isEmpty())
				{
					categories.add(ans);
				}
			}
			return categories;
			}
			else {
				categories.add(input);
				return categories;
			}
		}
		public void viewTask(String priority,List<Task> tasks)
		{
			if(!tasks.isEmpty())
			{
				System.out.println("\n----- "+ priority +" priority");
				for(Task task:tasks) {
				System.out.println("Task ID: "+task.getId()+" | "+"TaskName:" +task.getTaskname());
				System.out.println("TaskDescription : "+task.getTaskDescription());
				System.out.println("DueDate:"+datetostring(task.getdueDate()));
				System.out.println("priority:"+(task.getpriority()));
				}
			}
		}
		public void viewCategories()
		{
			HashMap<String,List<Task>> taskbycategories=new HashMap<>();
			{
				for(Task task:tasks.values())
				{
					for(String cat:task.getcategories())
					{
						if(!taskbycategories.containsKey(cat))
						{
							taskbycategories.put(cat, new ArrayList<>());
							taskbycategories.get(cat).add(task);
						}
						else {
							taskbycategories.get(cat).add(task);
						}
					}
				}
			}
			for(String categories:taskbycategories.keySet())
			{
				System.out.println("---------"+categories+"--------");
				for(Task task:taskbycategories.get(categories))
				{
					if(!tasks.isEmpty())
					{
						System.out.println("Task ID: "+task.getId()+" | "+"TaskName:" +task.getTaskname());
						System.out.println("TaskDescription : "+task.getTaskDescription());
						System.out.println("DueDate:"+datetostring(task.getdueDate()));
						System.out.println("priority:"+(task.getpriority()));
						System.out.println("Categories: "+ formatcategories(task.getcategories()));
					}
				}
			}
			
		}
		public void viewPriority()
		{
			HashMap<Priority,List<Task>> taskbypriority=new HashMap<>();
			for(Priority p:Priority.values())
			{
				taskbypriority.put(p, new ArrayList<>());
			}		
			for(Task task:tasks.values())
			{
				taskbypriority.get(task.getpriority()).add(task);
			}	
			viewTask("HIGH",taskbypriority.get(Priority.HIGH));
			viewTask("MEDIUM",taskbypriority.get(Priority.MEDIUM));
			viewTask("LOW",taskbypriority.get(Priority.LOW));
		}
		public Priority getpriority()
		{
			System.out.println("Enter the priority (HIGH|LOW|MEDIUM):");
			String p=sc.next().toUpperCase();
			try {
				return Priority.valueOf(p);
			}
			catch(Exception e)
			{
				System.out.print("Invalid priority defaulting to MEDIUM");
				return Priority.MEDIUM;
			}
			
		}
		public Date getdate()
		{
			System.out.println("Enter the date: format(dd-mm-yyyy)");
			String strdate=sc.next();
			boolean isvalid=isValidDate(strdate,"dd-MM-yyyy");
			if(isvalid==false)
			{
				System.out.println("please enter date in correct format");
				return null;
			}
			SimpleDateFormat dateFormat=new SimpleDateFormat("dd-MM-yyyy");
			try {
				Date date=dateFormat.parse(strdate);
				if(date.before(new Date()))
				{
					System.out.println("please enter future date");
					return null;
				}
				return date;
			}
			catch(Exception e)
			{
				System.out.print("Date is invalid! please enter Valid Date");
				return null;
			}
			
		}
		public String datetostring(Date duedate)
		{
			SimpleDateFormat s=new SimpleDateFormat("dd-MM-yyyy");
			String date=s.format(duedate);
			return date;
		}
		public static boolean isValidDate(String dateStr, String pattern) {
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
	        try {
	            LocalDate.parse(dateStr, formatter);
	            return true;
	        } catch (DateTimeParseException e) {
	            return false;
	        }
	    }
}
