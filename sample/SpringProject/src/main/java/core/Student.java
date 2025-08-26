package core;

public class Student {
	private int regno ;
	private String stdName;
	public int getRegno() {
		return regno;
	}
	public void setRegno(int regno) {
		this.regno = regno;
	}
	public String getStdName() {
		return stdName;
	}
	public void setStdName(String stdName) {
		this.stdName = stdName;
	}
	public Student(int regno, String stdName) {
		super();
		this.regno = regno;
		this.stdName = stdName;
	}
	

}
