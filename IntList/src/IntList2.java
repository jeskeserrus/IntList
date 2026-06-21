import java.util.Arrays;

/**
 * @invar | 0 <= getLengte()
 * @invar | getLengte() <= getElementen().length
 */
public class IntList2 {

	/**
	 * @invar | 0 <= size
	 * @peerObject
	 */
	private int size;
	
	/**
	 * @invar | data.length >= 0
	 * @peerObject
	 */
	private int[] data;
	
	/**
	 * @post | getLengte() == 0
	 * @post | getElementen().length == 0
	 */
	public IntList2() {
		data = new int[0];
		size = 0;
	}
	
	/**
	 * @post | getLengte() >= 0
	 */
	public int getLengte() {
		return size;
	}
	
	/**
	 * @pre | 0 <= index && index < getLengte()
	 * 
	 * @post | getLengte() == old(getLengte())
	 * @post | result == getElementen()[index]
	 */
	public int getElementOpIndex(int index) {
		return data[index];
	}
	
	/**
	 * @post | getElementen().length >= 0
	 * @creates | result
	 */
	public int[] getElementen(){
		return data.clone();
	}
	
	/**
	 * @post | getLengte() == old(getLengte()) + 1
	 * @post | getElementOpIndex(old(getLengte())) == value
	 * 
	 * @mutates | getLengte(), getElementen()
	 */
	public void add(int value) {
		if (size == data.length)
			grow();
		data[size] = value;
		size++;
	}
	
	/**
	 * @post | getLengte() == old(getLengte())
	 * @post | getElementen().length == old(getElementen().length) + 1
	 * 
	 * @mutates | getElementen()
	 */
	private void grow() {
		int[] bigger = new int[data.length +1];
		for (int i = 0; i < size; i++)
			bigger[i] = data[i];
		data = bigger;
	}
	
	/**
	 * @pre | getLengte() > 0 
	 * 
	 * @post | getLengte() == old(getLengte()) - 1
	 * 
	 * @mutates | getElementen(), getLengte()
	 */
	public void remove() {
		int[] nieuw = new int[size-1];
		for (int i = 0; i < size -1; i++)
			nieuw[i] = data[i];
		data = nieuw;
		size--;
	}
}
