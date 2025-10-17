package hola;

public class Ejecucion {

	public static void main(String[] args) {
		Pair<Integer> p = new Pair<>(10, 20);
		
		int f = p.getFirst();
		System.out.println(p.getFirst());
		System.out.println(f - 1);
		
		Pair<String> ps = new Pair <>("primero", "segundo");
		System.out.println(ps.getFirst());
		System.out.println(ps.getSecond());
	}

}
