package packageB;

import packageA.ClassB;

public class ClassG {
	public void peter() {
		System.out.println("peter-Absent");
	}
	public void ben() {
		System.out.println("ben-present");
		}
	public static void main(String[] orgs)
	{
		ClassG g = new ClassG();
		ClassF f = new ClassF();
		
		g.ben();
		g.peter();
		f.tony();
		f.steve();
	}

}
