import model.Author;
import model.Books;
import model.Category;
import repository.AuthorRepository;
import repository.BookRepository;
import repository.CategoryRepository;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Author a1 = new Author(1, "Sh.Murtaza");
        Author a2 = new Author(2, "I.Yessenberlin");

        Category c1 = new Category(1, "Novel");
        Category c2 = new Category(2, "Historical Trilogy");

        AuthorRepository authorRepo = new AuthorRepository();
        CategoryRepository categoryRepo = new CategoryRepository();
        BookRepository bookRepo = new BookRepository();

        authorRepo.create(a1);
        authorRepo.create(a2);

        categoryRepo.create(c1);
        categoryRepo.create(c2);

        Books book1 = new Books(1, "Ai men Aisha", a1, c1, true);
        Books book2 = new Books(2, "Koshpendiler", a2, c2, true);
        Books book3 = new Books(3, "Qyzyl Zhebe", a1, c2, true);
        Books book4 = new Books(4, "Khan Kene", a2, c2, true);

        bookRepo.create(book1);
        bookRepo.create(book2);
        bookRepo.create(book3);
        bookRepo.create(book4);


        List<Books> books = bookRepo.getAll();
        System.out.println("\n--- ALL BOOKS ---");
        for (Books b : books) {
            System.out.println(b);
        }
    }
}
