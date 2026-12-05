package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	Collectible[] mCollArr; // the array of Collectibles that is stored in the field of this class
	int storedItem;// the number of items stored in collArr (the number of Collectibles that have been added to the inventory)

	public NaiveInventory() {
		mCollArr = new Collectible[INITIAL_CAPACITY];
		storedItem = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (mCollArr.length == storedItem) {
			Collectible [] newArr = new Collectible[mCollArr.length * 2];
			for 
			(int i = 0; i < mCollArr.length; i++) {
				newArr[i] = mCollArr[i];
			}
			mCollArr = newArr;
			newArr[storedItem+1] = collectible;
			storedItem++;
		}
	}

	@Override
	public float getTotalWeight() {
		float weight = 0.f;
		for (int i = 0; i < storedItem; i++) {
			weight += mCollArr[i].getWeight();
		}
		return weight;
	}

	@Override
	public int getCurrentCount() {
		return storedItem;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return mCollArr;
	}
}
