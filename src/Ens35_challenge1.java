import java.util.Random;
public class Ens35_challenge1 {

	public static void main(String[] args) {
		Random random = new Random();
		int people = random.nextInt(30)+1;
		int people1 = random.nextInt(10)+1;
		
		while (people > 0) {
			if(people <= people1) {
				System.out.println("現在の待ち人数：" + people + "人です");
				System.out.println("お待たせいたしました、" + people + "名様お席にご案内いたします");
			}else {
				System.out.println("現在の待ち人数：" + people + "人です");
				System.out.println("お待たせいたしました、" + people1 + "名様お席にご案内いたします");	
			}
			people -=people1;
		}
	}

}