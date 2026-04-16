package com.example;
import org.hibernate.*;
public class MemberImpl {
    private Session session;

    public MemberImpl(Session session) {
        this.session = session;
    }

    public void register(Member m){
        Transaction tx = session.beginTransaction();
        session.persist(m);
        tx.commit();

    }
    public Member getMember(int id) {
        return session.get(Member.class, id);
    }

    public boolean isValidMember(int id) {
        return getMember(id) != null;
    }

    public void issueBook(int mid, int bid){
        Transaction tx = session.beginTransaction();
        Book b= session.get(Book.class,bid);

        if(b!=null && b.getStatus().equals("Available")){
            b.setStatus("Issued");
            session.merge(b);
            tx.commit();
            System.out.println("Book Issued!");
        }
        else {
            System.out.println("Not Available");
            tx.rollback();
        }
    }
    public void returnBook(int bid) {
        Transaction tx = session.beginTransaction();

        Book b = session.get(Book.class, bid);

        if (b != null) {
            b.setStatus("Available");
            session.merge(b);
            tx.commit();
            System.out.println("Returned!");
        }
        else{
            System.out.println("Book cannot be returned");
        }
    }
}
