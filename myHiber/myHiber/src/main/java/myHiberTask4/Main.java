package myHiberTask4;

import lombok.Getter;

public class Main {
    public static void main(String[] args) {
       Service service = new Service();
       Author author = new Author("Александр Пушкин");
       service.addAuthor(author);

    }
}

