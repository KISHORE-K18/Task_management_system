package TaskManagementSystem;
import java.util.*;
public class Task {
	private int taskid;
	private String taskname;
	private String taskDescription;
	Date dueDate;
	Priority priority;
	Set<String> categories;
	Task(int id,String taskname,String taskDescription,Date dueDate,Priority priority,Set<String> categories)
	{
		this.taskid=id;
		this.taskname=taskname;
		this.taskDescription=taskDescription;
		this.dueDate=dueDate;
		this.priority=priority;
		this.categories=categories;
	}
	public int getId()
	{
		return this.taskid;
	}
	public String getTaskname()
	{
		return this.taskname;
	}
	public String getTaskDescription()
	{
		return this.taskDescription;
	}
	public Date getdueDate()
	{
		return this.dueDate;
	}
	public Priority getpriority()
	{
		return this.priority;
	}
	public Set<String> getcategories()
	{
		return this.categories;
	}
	
}
