public class Book {

    private int id;
    private String name;
    private boolean borrowed;
    private String borrowedBy;

    public Book(){}

    public Book(int id, String name) {
        this.id = id;
        this.name = name;
        this.borrowed = false;
        this.borrowedBy = "";
    }

    public int getId() { 
        return id; 
    }

    public void setId(int id){
        this.id = id;
    }

    public String getName() { 
        return name; 
    }

    public void setName(String name){
        this.name = name;
    }

    public boolean getBorrowed() { 
        return borrowed; 
    }

    public void setBorrowed(boolean borrowed){
        this.borrowed = borrowed;
    }

    public String getBorrowedBy() { 
        return borrowedBy; 
    }

    public void setBorrowedBy(String borrowedBy){
        this.borrowedBy = borrowedBy;
    }

    public void borrow(String username) {
        borrowed = true;
        borrowedBy = username;
    }

    public void returnBook() {
        borrowed = false;
        borrowedBy = "";
    }

    public String toString() {
        return id + " - " + name;
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Book)) return false;

        Book b = (Book) obj;
        return this.id == b.id;
    }
}