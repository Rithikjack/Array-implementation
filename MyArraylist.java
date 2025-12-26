package ArrayListImplementation;
import java.util.*;

public class MyArraylist {
	private Object [] data;
	private int size;
	
//	public static Object[] Arraysaslist(Object...a){
//		return a;
//	}
	
//	public MyArraylist() {
//		data = new Object[10];
//		size=0; 
//	}
	
	public MyArraylist(Object... elements) {
        data = new Object[10];   
        size = 0;
        
        for (Object e : elements) {
            add(e);
        }
    }

	//check index 
	public boolean checkindex(int index) {
		return (index < 0 || index >= size);
	}
	// Increase capacity is when full
	public void ensurecapacity() {
		if (size == data.length) {
			int newcapacity=((data.length)*3/2)+1;
			Object [] newArray = new Object [newcapacity];
			
			for (int i=0;i<data.length;i++) {
				newArray[i]=data[i];
			}
			data = newArray;
		}
	}
	
	//Add element at end
	public void add(Object element) {
		ensurecapacity();
		data[size++]=element;	
	}
	
	
	//Add at give index
	public void add(int index,Object element) {
		if (checkindex(index)) {
			throw new IndexOutOfBoundsException("Index"+index);
		}
		ensurecapacity();
		for (int i =size-1;i>=index;i--) {
			data[i+1]=data[i];
		}
		data[index]=element;
		size ++;
	}
	
	// get element 
	public Object get(int index) {
		if (checkindex(index)) {
			throw new IndexOutOfBoundsException("Index"+index);
		}
		return data[index];
	}
	
	//Remove element at index
	public Object remove(int index) {
		if (checkindex(index)) {
			throw new IndexOutOfBoundsException("Index"+index);
		}
		
		Object removed = data[index];
		for (int i=index; i<size-1;i++) {
			data[i]=data[i+1];		
		}
		size--;
		return removed;	
	}
	
	//size of List
//	public int size() {
//		return size;
//	}
	
	public String toString() {
		StringBuffer ans = new StringBuffer("[");
		for (int i=0;i<size-1;i++) {
			ans.append(data[i]+",");
		}
		ans.append(data[size-1]+"]");
		return new String(ans);
	}
	
	public static void main(String[] args) {
		 MyArraylist bag = new MyArraylist(10,20.2);
		 bag.add(30);
		 bag.add(80);
		 bag.add(90);
		 bag.add(100);
		 System.out.println(bag);
		 bag.remove(1);
		 System.out.println(bag);
		 System.out.println(bag.get(2));
		 bag.add(2, "java");
		 System.out.println(bag);
		 
	}
	

}
