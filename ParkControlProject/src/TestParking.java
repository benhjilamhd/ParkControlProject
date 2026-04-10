
public class TestParking {

	public static void main(String[] args) {
		Vehicule[] v = new Vehicule[4];
		
		v[0] = new Voiture("1234", "Dacia", 4);
		v[1] = new Moto("1234", "Yamaha", false);
		v[2] = new Camion("1234", "Dacia", 200);
		
		for (int i=0; i<v.length; i++) {
			System.out.println("Vehicule : " + i+1);
			v[i].stationner();
			v[i].afficher();
		}

		
		for (int i=0; i<v.length; i++) {
			if (v[i] instanceof Voiture) {
			v[i].stationner();
			v[i].afficher();
			}
		}
		
		
	}
	
	Vehicule x = new Moto("11C22", "Yamaha", true);
	Voiture v1 = (Voiture) x;
	System.out.println("Downcasting reussi!");


}
