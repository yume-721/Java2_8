
public class Exp8_store {
	 public static void main(String[] args) {
		 
		 Exp8_food  plane= new Exp8_food();
		 plane.name = "ハンバーガー";
		 plane.Value = 190;
		 plane.calorie = 259;
		 
		 System.out.println("品名:" + plane.name + " 値段:" + plane.Value  + "円"+ " カロリー:" + plane.calorie + "カロリー");
		 
		 Exp8_food tukimi = new Exp8_food();
		 tukimi.name = "月見バーガー";
		 tukimi.Value = 440;
		 tukimi.calorie = 401;
		 
		 System.out.println("品名:" + tukimi.name + " 値段:" + tukimi.Value  + "円"+ " カロリー:" + tukimi.calorie + "カロリー");
		 
		 Exp8_food newProduct = new Exp8_food();
		 System.out.println("品名:" + newProduct.name + " 値段:" + newProduct.Value + " カロリー:" + newProduct.calorie);
	 }

}
