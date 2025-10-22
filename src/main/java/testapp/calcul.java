package testapp;
public class calcul{
	public int somme (int a,int b) {
		return a+b;
		
	}
	public int division (int x,int y) {
		if(y==0) {
			return 0;
		}
		return x/y;
	}
}