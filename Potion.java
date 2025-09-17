public class Potion extends CaseBonus{
	public int value;

	public Potion(int v, int x, int y){
		super(x, y, "potion");
		this.value = v;
	}

	public String getLabel(){
		return (""+this.value);
	}

	public int getValue(){
		return this.value;
	}

	public void setValue(int val){
		this.value = val;
	}
}