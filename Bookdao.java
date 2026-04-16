package com.example;
import org.hibernate.Session;


public class Bookdao {
    private Session ses;

    public Bookdao(Session ses) {
        this.ses = ses;
    }

    public void add(Book b){
        ses.persist(b);
    }

    public Book get(int id){
        return ses.get(Book.class,id);
    }

    public void update(Book b){
        ses.merge(b);

    }
    public void delete(Book b){
        ses.remove(b);
    }

   


}
