
public class Main {

	public Main() {
		Person ps = new Person("21MI0106","Sinta Larasati", 23);
		ps.idanggota();
		ps.nama();
		ps.umur();
		
		System.out.println("");
		
		Lecturer dsn = new Lecturer("19DSN71", "Ranty Maria", 26, "Sistem Informatika", 6000000);
		dsn.idanggota();
		dsn.nama();
		dsn.umur();
		dsn.Dosen();

		System.out.println("");

		Student st = new Student("21MI0106", "Sinta Larasati", 23, "Manajemen Informatika", 4);
		st.idanggota();
		st.nama();
		st.umur();
		st.jurusan();
	}
	public static void main(String[]args) {
		new Main();
	}
}
