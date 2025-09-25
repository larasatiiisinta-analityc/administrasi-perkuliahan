
public class Lecturer extends Person {
	 private String faculty;
	 private int salary;
	
	public Lecturer(String id, String name, int age, String faculty, int salary) {
		super(id, name, age);
		this.faculty = faculty;
		this.salary = salary;
	}
	@Override
	public void idanggota() {
		System.out.println("Id	: " + getId());
	}
	@Override
	public void nama() {
		System.out.println("Nama	: " + getName());
	}
	@Override
	public void umur() {
		System.out.println("Umur	: " + getAge());
	}
	public void Dosen() {
       System.out.println("Salary 	: "+salary);
       System.out.println("Faculty	: " + faculty);
	}
	public String getFaculty() {
		return faculty;
	}
	public void setFaculty(String faculty) {
		this.faculty = faculty;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}

}