package myHiberTask4;

import org.hibernate.Session;
import org.hibernate.Transaction;

import static myHiberTask4.HibernateUtil.sessionFactory;

public class Service {

     public void addAuthor(Author author) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.save(author);
            transaction.commit();
        }
    }
    public void addBook(Book book) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.save(book);
            transaction.commit();
        }
    }

   public void addBooks(Author author, String title) {
       try (Session session = sessionFactory.openSession()) {
           session.beginTransaction();

           Book book = new Book(title);
           author.addBook(book);

           session.save(author);
           session.getTransaction().commit();
       }
   }
}
