package student.util;

public class Main {
	public static void main(String[] args) {
		int score = 50;
		Student taro = new Student();
		taro.name = "太郎";
//		taro.showName();
		
		Teacher teacher = new Teacher();
//		sudo.introduce(taro);
		
		System.out.println("呼び出し元のscore:" + score);
		teacher.changeScore(score);
		System.out.println("呼び出し元のscore:" + score);
		
		System.out.println("-----------------------");
		
		System.out.println("呼び出し元のscore:" + taro.name);
		teacher.rename(taro);
		System.out.println("呼び出し元のscore:" + taro.name);
	}
}
