package pkg;
import java.util.Scanner;

public class myQueue {	
	/*  FIRST IN FIRST OUT  */
	Node head;
	Node tail;

	/* 
		Postcondition: The top will be null.
	*/
	public myQueue() {
		head = null;
		tail = null;
	}

	/*
		Adds a node to the end of the queue
	*/
	public void enqueue(int data){
		Node newNode = new Node(data);
		if (tail == null) {
			head = newNode;
			tail = newNode;
		} else {
			tail.next = newNode;
			tail = newNode;
		}
	}

	/*
		Removes a node from the front of the queue
	*/
	public int dequeue(){
		if (head == null) {
			throw new IllegalStateException("Queue is empty");
		}
		int data = head.data;
		head = head.next;
		if (head == null) {
			tail = null;
		}
		return data;
	}

	/*
		Checks if the stack is empty. 
	*/
	public boolean isEmpty(){
		return head == null;
	}

	/* 
		Returns the value of the frontmost element
	*/
	public int front(){
		if (head == null) {
			throw new IllegalStateException("Queue is empty");
		}
		return head.data;
	}

	/*
		Returns the value at the end of the queue
	*/
	public int back(){
		if (tail == null) {
			throw new IllegalStateException("Queue is empty");
		}
		return tail.data;
	}

}
