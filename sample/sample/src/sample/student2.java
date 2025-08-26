package sample;
import java.util.ArrayList;
import java.util.Scanner;


public class student2 {
	public static void main(String[] args) {
		ArrayList<student> studentlist	= new ArrayList<student>();
		System.out.println("ENTER DETAILS");
		Scanner sc = new Scanner(System.in);
		for(int i = 0; i < 1; i++) {
			System.out.println("name");
			String name = sc.nextLine();
			System.out.println("regno:");
			int regno = sc.nextInt();
			sc.nextLine();
			System.out.println("sub1 marks:");
			int sub1 = sc.nextInt();
			sc.nextLine();
		    System.out.println("sub2 marks:");
		    int sub2 = sc.nextInt();
			sc.nextLine();
			System.out.println("sub3 marks:");
			int sub3 = sc.nextInt();
			sc.nextLine();
			studentlist.add(new student(regno,name,sub1,sub2,sub3));
			
		}
		
		for(student std: studentlist) {
		
			System.out.println(std.getStudentname());
			int total = std.getSub1()+std.getSub2()+std.getSub3();
			double avg = total /3;
			System.out.print(avg);
			if ( std.getSub1()<40 ||std.getSub2()<40||std.getSub3()<40   ) {
				System.out.println("fail");
				}else {
				System.out.println("pass");
			}
		}
			
			
	}
}
	