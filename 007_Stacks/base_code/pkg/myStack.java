package pkg;
import java.util.Scanner;
import java.util.EmptyStackException;
public class myStack {
	/*  LAST IN FIRST OUT  */
	Node top;

	/* 
		Postcondition: The top will be null.
	*/
	public myStack() {
		top = null;
	}

	/*
		Insert a new Node on top of the stack
	*/
	public void push(int data){
		Node node = new Node(data);
		node.next = top;
		top = node;
	}

	/*
		Removes the top node of the stack
	*/
	public int pop(){
		if(isEmpty()) {
			throw new EmptyStackException();
		}
		Node node = top;
		if(top.getNext() != null) {
			top = top.getNext();

		}
		else {
			top = null;
		}

		return node.getData();
	}

	/*
		Returns the top value of the stack. Doesn't pop. 
	*/
	public int peek(){
		if(isEmpty()) {
			throw new EmptyStackException();
		}
		return top.getData();
	}

	/*
		Checks if the stack is empty. 
	*/
	public boolean isEmpty(){
		if(top == null) return true;
		return false;
	}
}
