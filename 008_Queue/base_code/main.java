import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;

class main {
	public static void main(String args[]) {

		int[] arr = new int[10];
		Randomize(arr);

		for(int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		myQueue[] queues = new myQueue[10];

		for(int i = 0; i < queues.length; i++) {
			queues[i] = new myQueue();
		}

		RadixSort(queues, arr);

		System.out.println();
		for(int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}

	}

	public static void Randomize(int[] arr) {
		Random rand = new Random();
		for(int i = 0; i < arr.length; i++) {
			arr[i] = rand.nextInt(100);
		}
	}

	public static int GetDigit(int number, int digitPlace) {
		return (number / (int)Math.pow(10, digitPlace)) % 10;
	}

	public static void RadixSort(myQueue[] queues, int[] arr) {
		int max = 0;
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] > max) {
				max = arr[i];
			}
		}

		int digitPlace = 0;
		int divisor = 1;
		while(max / divisor > 0) {
			for(int i = 0; i < arr.length; i++) {
				int digit = GetDigit(arr[i], digitPlace);
				queues[digit].enqueue(arr[i]);
			}

			int index = 0;
			for(int i = 0; i < queues.length; i++) {
				while(!queues[i].isEmpty()) {
					arr[index] = queues[i].dequeue();
					index++;
				}
			}

			if(divisor > max / 10) {
				break;
			}
			divisor *= 10;
			digitPlace++;
		}

	}
}
