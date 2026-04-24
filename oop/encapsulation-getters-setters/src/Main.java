//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Book book1=new Book("The lord of rings",500);
        Book book2=new Book("The fifth Mountain",400);
        Book book3=new Book("The Davenci code",470);
       Book[] books={book1,book2,book3};
       Library library=new Library("Asmara public library",1920,books);
       library.display();
      }
    }
