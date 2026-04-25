package courseRegistration;
import tree.Tree;
import queue.LinkedQueue;

public class Course {

	private int CRN;
	private String courseName;
	private int capacity;
	
	private Tree<Student> enrolled;
	private LinkedQueue<Student> waitingList;
	
	public Course(int cRN, String courseName, int capacity) {
		super();
		CRN = cRN;
		this.courseName = courseName;
		this.capacity = capacity;
		this.enrolled = new Tree<>();
		this.waitingList = new LinkedQueue<>();
	}

	public int getCRN() {
		return CRN;
	}

	public void setCRN(int cRN) {
		CRN = cRN;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public Tree<Student> getEnrolled() {
		return enrolled;
	}

	public void setEnrolled(Tree<Student> enrolled) {
		this.enrolled = enrolled;
	}

	public LinkedQueue<Student> getWaitingList() {
		return waitingList;
	}

	public void setWaitingList(LinkedQueue<Student> waitingList) {
		this.waitingList = waitingList;
	}
	
	
	
	
}
