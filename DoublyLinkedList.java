import java.util.Iterator;
import java.util.NoSuchElementException;

public class DoublyLinkedList<T> implements List<T> {
	private Node head, tail;
	private int numberOfElements;

	public DoublyLinkedList() {
		head = null;
		tail = null;
		numberOfElements = 0;
	}
	
	@Override
	public void addLast(T item) {
		Node newNode = new Node(item);
    	if (tail == null) { // empty list
        	head = tail = newNode;
    	} else {
        	tail.next = newNode;
        	newNode.previous = tail;
        	tail = newNode;
    	}
    	numberOfElements++;
	}

	@Override
	public void addFirst(T item) {
		Node newNode = new Node(item);
    	if (head == null) { // empty list
        	head = tail = newNode;
    	} else {
        	newNode.next = head;
        	head.previous = newNode;
        	head = newNode;
    	}
		numberOfElements++;
	}

	@Override
	public T get(int position) {
		if (position < 0 || position >= numberOfElements) {
			return null;
		}
	
		Node current = head;
		for (int i = 0; i < position; i++) {
			current = current.next;
		}
	
		return current.data;
	}

	@Override
	public void print() {
		Node current = head;
    	while (current != null) {
        	System.out.print(current.data + " ");
        	current = current.next;
    	}
    	System.out.println();
	}

	@Override
	public void printBackwards() {
		Node current = tail;
    	while (current != null) {
        	System.out.print(current.data + " ");
        	current = current.previous;
    	}
    	System.out.println();	
	}

	@Override
	public boolean remove(T item) {
		if (head == null) {
			return false;
		}
	
		Node current = head;
	
		while (current != null) {
			if (current.data.equals(item)) {
	
				// only one element
				if (head == tail) {
					head = tail = null;
				}
				// removing head
				else if (current == head) {
					head = head.next;
					head.previous = null;
				}
				// removing tail
				else if (current == tail) {
					tail = tail.previous;
					tail.next = null;
				}
				// removing middle
				else {
					current.previous.next = current.next;
					current.next.previous = current.previous;
				}
	
				numberOfElements--;
				return true;
			}
	
			current = current.next;
		}
	
		return false;
	}

	@Override
	public boolean isEmpty() {
		return numberOfElements == 0;
	}

	@Override
	public int getLength() {
		return numberOfElements;
	}
	
	/** 
	 * Inner class representing a node in the linked list
	 */

	private class Node
	{
		private T data;
		private Node next, previous;

		private Node(T data) {
			this(data,null,null);
		}

		private Node (T data, Node next, Node prev) {
			this.data = data;
			this.next = next;
			this.previous = prev;
		}
	}
	public Iterator<T> iterator() {
		return new DLLIterator();
	}

	private class DLLIterator implements Iterator<T> {
		private Node current = head;

		@Override
		public boolean hasNext() {
			return current != null;
		}

		@Override
		public T next() {
			if (current == null) throw new NoSuchElementException();
			T data = current.data;
			current = current.next;
			return data;
		}
	}

}

