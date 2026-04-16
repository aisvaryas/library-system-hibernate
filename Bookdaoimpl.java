package com.example;
import org.hibernate.*;

public class Bookdaoimpl {
    private Bookdao dao;
    private Session ses;
    public Bookdaoimpl(Session ses) {
        this.ses = ses;
        this.dao = new Bookdao(ses);
    }

    public void addBook(Book b) {
        Transaction tx = ses.beginTransaction();
        try {
            dao.add(b);
            tx.commit();
            System.out.println("Book Added!");
        } catch (Exception e) {
            tx.rollback();
            System.out.println(e.getMessage());
        }
    }

    public Book searchBook(int id) {
        return dao.get(id);
    }

    public void updateBook(Book b) {
        Transaction tx = ses.beginTransaction();
        try {
            dao.update(b);
            tx.commit();
            System.out.println("Updated!");
        } catch (Exception e) {
            tx.rollback();
            System.out.println(e.getMessage());
        }
    }

    public void deleteBook(int id) {
        Transaction tx = ses.beginTransaction();
        try {
            Book b = dao.get(id);
            if (b != null) {
                dao.delete(b);
                tx.commit();
                System.out.println("Deleted!");
            } else {
                System.out.println("Not Found");
                tx.rollback();
            }
        } catch (Exception e) {
            tx.rollback();
            System.out.println(e.getMessage());
        }
    }




    

}
