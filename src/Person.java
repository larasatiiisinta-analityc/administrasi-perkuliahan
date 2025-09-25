
public class Person {
	    private String id;
	    private String name;
	    private int age;
		
		public Person(String id, String name, int age) {
			super();
			this.id = id;
			this.name = name;
			this.age = age;
		}
		public void idanggota() {
			System.out.println("Nomor Id: " + id);
		}
	    public void nama() {
			System.out.println("Nama	: " + name);
		}
	    public void umur() {
			System.out.println("Umur	: " + age);
		}
		public String getId() {
			return id;
		}
		public void setId(String id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public int getAge() {
			return age;
		}
		public void setAge(int age) {
			this.age = age;
		}
}
	    