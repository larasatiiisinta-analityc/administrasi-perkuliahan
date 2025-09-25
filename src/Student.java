
public class Student extends Person {
	private String major;
	private float gpa;
	
	public Student(String id, String name, int age, String major, float gpa) {
		super(id, name, age);
		this.major = major;
		this.gpa = gpa;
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

	public void jurusan() {
		System.out.println("Jurusan	: " + major);
		System.out.println("Indeks pencapaian : " + gpa);
	}
	public String getMajor() {
		return major;
	}
	public void setMajor(String major) {
		this.major = major;
	}
	public float getGpa() {
		return gpa;
	}
	public void setGpa(float gpa) {
		this.gpa = gpa;
	}
}