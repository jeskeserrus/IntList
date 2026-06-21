import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class IntList2Test {

	@Test
	void testGetLengte() {
		IntList2 intList = new IntList2();
		assertEquals(intList.getLengte(), 0);
		intList.add(4);
		assertEquals(intList.getLengte(), 1);
		
		intList.add(2);
		
		assertEquals(intList.getLengte(), 2);
	}

	@Test
	void testGetElementOpIndex() {
		IntList2 intList = new IntList2();
		intList.add(4);
		assertEquals(intList.getElementOpIndex(0), 4);
	}
	
	@Test
	void testGetElementen() {
		IntList2 intList = new IntList2();
		intList.add(4);
		assertArrayEquals(new int[] {4}, intList.getElementen());
	}
	
	@Test
	void testConstructor() {
		IntList2 intList = new IntList2();
		
		assertEquals(0, intList.getLengte());
		assertArrayEquals(new int[] {}, intList.getElementen());
	}
	
	@Test
	void testRemove() {
		IntList2 intList = new IntList2();
		intList.add(4);
		intList.add(2);
		
		intList.remove();
		
		assertEquals(1, intList.getLengte());
		assertArrayEquals(new int[] {4}, intList.getElementen());
	}
}
