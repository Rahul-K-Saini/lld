import java.util.ArrayList;
import java.util.List;

class Book {

  private String id;
  private boolean isIssued;
  private Member issuedTo;

  Book(String id) {
    this.id = id;
  }

  public void issueBook(Member member) {
    if (!isIssued) {
      isIssued = true;
      issuedTo = member;
      System.out.println("Book " + id + " issued to " + member.getId());
    } else {
      System.out.println("Book " + id + " is already issued to " + issuedTo.getId());
    }
  }

  public void returnBook() {
    if (isIssued) {
      System.out.println("Book " + id + " returned");
      isIssued = false;
      issuedTo = null;
    } else {
      System.out.println("Book " + id + " is not issued to anyone");
    }
  }

  public void readBookDetails() {
    System.out.println("Book ID: " + id);
    System.out.println("Issued: " + isIssued);
    if (isIssued) {
      System.out.println("Issued to: " + issuedTo.getId());
    }
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public boolean isIssued() {
    return isIssued;
  }

  public void setIssued(boolean isIssued) {
    this.isIssued = isIssued;
  }

  public Member getIssuedTo() {
    return issuedTo;
  }

  public void setIssuedTo(Member issuedTo) {
    this.issuedTo = issuedTo;
  }
}

class Member {

  private String id;
  private Book issuedBook;

  public Book getIssuedBook() {
    return issuedBook;
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public void issueBook(Book book) {
    book.issueBook(this);
  }

  public void returnBook(Book book) {
    book.returnBook();
  }

  Member(String id) {
    this.id = id;
  }

}

class Library {

  private List<Book> books;

  public List<Book> getBooks() {
    return books;
  }

  void addBook(Book book) {
    books.add(book);
  }

  Library() {
    books = new ArrayList<>();
  }

}

public class Codechef2 {
  public static void main(String[] args) {

    Library lib = new Library();

    Book b1 = new Book("B1");
    Book b2 = new Book("B2");

    lib.addBook(b1);
    lib.addBook(b2);

    Member m = new Member("M1");

    m.issueBook(b1);
    m.returnBook(b1);
  }
}
