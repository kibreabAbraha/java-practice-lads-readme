public class Library {
    String name;
    int year;
    Book[] books;
    Library(String name,int year,Book[] books){
        this.name=name;
        this.year=year;
        this.books=books;
    }
    void display(){
        System.out.println(this.name + " is built in " + this.year);
        System.out.println("Availab Books :");
        for (Book boo:books){
            System.out.println(boo.displaying());
        }
    }
}
