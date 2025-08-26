package sample;

public class Book {
	public int id;
	public String title;
	public double price;
	public int getId() {
		return id;
	}
	
	public Book(int id, String title, double price) {
		super();
		this.id = id;
		this.title = title;
		this.price = price;
	}

	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public void display() {
		System.out.println("ID:"+id);
		System.out.println("Title:"  +title);
		System.out.println("Price:"+  price);
} 
}