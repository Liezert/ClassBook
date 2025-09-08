public class Book {
    private String title;
    private int year;
    private double price; 
    
    public Book () {
        title = "Take A Chance With Me";
        year = 2024;
        price = 99000;
    }

    public Book (String title, int year, double price) {
        this.title = title;
        this.year = year;
        this.price = price;
    }

        //Getter and Setter 
    public String getTitle() {
        return title;
    }

    public void setTitle() {
        this.title = title;
    }

    public int getYear () {
        return year;
    }

    public void setYear () {
        this.year = year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice() {
        this.price = price;
    }

        //Method
        public void display() {
            System.out.println("Title: " + title );
            System.out.println("Year: " + year);
            System.out.println("Price:" + price);
        }

}
