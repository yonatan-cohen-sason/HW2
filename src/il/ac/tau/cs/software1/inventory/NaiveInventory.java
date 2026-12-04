package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {
	private Collectible [] Collectible_arr;
	private int amount_of_items_stored;
	private static final int INITIAL_CAPACITY = 100;

	// TODO: add the fields:
	//       - an array of Collectibles (it may be larger than the number of items actually stored)
	//       - an int that counts how many items are actually stored

	public NaiveInventory() {
		amount_of_items_stored = 0;
		this.Collectible_arr = new Collectible[INITIAL_CAPACITY];
	}

	@Override
	public void collect(Collectible collectible) {
		if (amount_of_items_stored < Collectible_arr.length){
			Collectible_arr[amount_of_items_stored] = collectible;
			amount_of_items_stored++;
		} else {
			Collectible [] old_arr = Collectible_arr;
			this.Collectible_arr = new Collectible[old_arr.length*2];
			for (int i = 0; i < old_arr.length; i++) {
				Collectible_arr[i] = old_arr[i];
			}
			amount_of_items_stored++;
			Collectible_arr[old_arr.length] = collectible;
		}
	}

	@Override
	public float getTotalWeight() {
		float total = 0;
		for (int i = 0; i < amount_of_items_stored; i++){
			Collectible col = Collectible_arr[i];
			total += col.getWeight();
		}
		return total;
	}

	@Override
	public int getCurrentCount() {
		return amount_of_items_stored;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return Collectible_arr;
	}
}
