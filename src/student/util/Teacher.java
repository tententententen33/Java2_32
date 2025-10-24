package student.util;

public class Teacher {

	void introduce(Student s) {
		System.out.println("この学生は" + s.name + "さんです。");
	}
	
	void changeScore(int i) {
		i = 100;
		System.out.println("メソッド名でのscore:" + i);
	}
	
	void rename(Student s) {
		s.name = "花子";
		System.out.println("メソッド内でのname:" + s.name);
	}
}
