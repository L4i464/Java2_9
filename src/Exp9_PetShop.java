
public class Exp9_PetShop {

	public static void main(String[] args) {
		
		Exp9_CatState cat = new Exp9_CatState();
		cat.name = "スコティッシュフォールド";
		cat.age = 5;
		cat.weight = 10;
		cat.blood = 'Ａ';
		cat.pedigree = true;
		
		System.out.println("種類：" + cat.name + 
				"　年齢：" + cat.age + "歳" + 
				"　体重：" + cat.weight + "kg" + 
				"　血液型：" + cat.blood + "型" + 
				"　血統書の有無：" + cat.pedigree);
		
		Exp9_CatState cat1 = new Exp9_CatState();
		cat1.name = "ラグドール";
		cat1.age = 3;
		cat1.weight = 6;
		cat1.blood = 'Ｂ';
		cat1.pedigree = false;
		
		System.out.println("種類：" + cat1.name + 
				"　年齢：" + cat1.age + "歳" + 
				"　体重：" + cat1.weight + "kg" + 
				"　血液型：" + cat1.blood + "型" + 
				"　血統書の有無：" + cat1.pedigree);
		
	}

}
