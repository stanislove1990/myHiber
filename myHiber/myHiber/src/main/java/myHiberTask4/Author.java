package myHiberTask4;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "authors" )
@Setter
@Getter
@NoArgsConstructor
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @OneToMany(mappedBy = "author",cascade = CascadeType.ALL, orphanRemoval = true)
    List<Book> bookList =new ArrayList<>();

    public Author(String name) {this.name = name;}

    // Метод для добавления книги
    public void addBook(Book book) {
        bookList.add(book);
        //связываем через внешнию ключ
        book.setAuthor(this);
    }

    // Метод для удаления книги
    public void removeBook(Book book) {
        bookList.remove(book);
        //удаляем связку внешнего ключа
        book.setAuthor(null);
    }
}
