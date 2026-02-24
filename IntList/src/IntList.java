import java.util.Arrays;

/**
 * Elke instantie van deze klasse slaat een reeks int-waarden op.
 * 
 * 
 */
public class IntList {
	
	private class Knoop {
		int element;
		Knoop volgende;
		
		Knoop(int element, Knoop volgende) {
			this.element = element;
			this.volgende = volgende;
		}
	}
	
	private Knoop[] getKnopen() {
		Knoop[] result = new Knoop[lengte];
		Knoop k = eerste;
		for (int i = 0; i < result.length; i++) {
			result[i] = k;
			k = k.volgende;
		}
		return result;
	}
	
	/**
	 * @invar | 0 <= lengte
	 * @invar | Arrays.stream(getKnopen()).allMatch(k -> k != null)
	 * @invar | lengte == 0 || getKnopen()[lengte - 1].volgende == null
	 */
	private int lengte;
	/**
	 * @representationObjects | getKnopen()
	 * @representationObject
	 */
	private Knoop eerste;
	
	/**
	 * @post | result != null
	 * @creates | result
	 */
	public int[] getElementen() {
		int[] result = new int[lengte];
		Knoop k = eerste;
		for (int i = 0; i < lengte; i++) {
			result[i] = k.element;
			k = k.volgende;
		}
		return result;
	}
	
	/**
	 * @post | result == getElementen().length
	 */
	public int getLengte() { return lengte; }
	
	/**
	 * @pre | 0 <= index && index < getLengte()
	 * @post | result == getElementen()[index]
	 */
	public int getElement(int index) {
		Knoop k = eerste;
		while (index > 0) {
			k = k.volgende;
			index--;
		}
		return k.element;
	}

	/**
	 * @post | getLengte() == 0
	 */
	public IntList() {}
	
	/**
	 * @mutates | this
	 * @post | getLengte() == old(getLengte() + 1)
	 * @post | Arrays.equals(getElementen(), 0, old(getLengte()), old(getElementen()), 0, old(getLengte()))
	 * @post | getElement(old(getLengte())) == element
	 */
	public void add(int element) {
		if (lengte == 0) {
			eerste = new Knoop(element, null);
		} else {
			Knoop k = eerste;
			while (k.volgende != null)
				k = k.volgende;
			k.volgende = new Knoop(element, null);
		}
		lengte++;
	}
	
	/**
	 * @pre | 0 < getLengte()
	 * @mutates | this
	 * @post | getLengte() == old(getLengte()) - 1
	 * @post | Arrays.equals(getElementen(), 0, getLengte(), old(getElementen()), 0, getLengte())
	 */
	public void removeLast() {
		if (lengte == 1) {
			eerste = null;
		} else {
			Knoop k = eerste;
			while (k.volgende.volgende != null)
				k = k.volgende;
			k.volgende = null;
		}
		lengte--;
	}
	
}

