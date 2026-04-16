package com.example;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.*;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure("hiber.cfg.xml").addAnnotatedClass(Book.class)
                    .addAnnotatedClass(Member.class).buildSessionFactory();

        Session session = factory.openSession();

        Bookdaoimpl bs = new Bookdaoimpl(session);
        MemberImpl m = new MemberImpl(session);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Admin 2.Member 3.Register 4.Exit");
            int ch = sc.nextInt();

            switch (ch) {

                
                case 1:
                    while (true) {
                        System.out.println("\n1.Add 2.Remove 3.Update 4.Search 5.Logout");
                        int a = sc.nextInt();

                        switch(a) {

                            case 1:
                                Book b = new Book();

                                System.out.print("Enter Book ID: ");
                                b.setBookId(sc.nextInt());
                                sc.nextLine(); 

                                System.out.print("Enter Book Name: ");
                                b.setBookName(sc.nextLine());

                                System.out.print("Enter Author Name: ");
                                b.setAuthorName(sc.nextLine());

                                System.out.print("Enter Price: ");
                                b.setPrice(sc.nextDouble());

                                b.setStatus("Available");

                                bs.addBook(b);
                                break;

                            case 2:
                                System.out.print("Enter ID: ");
                                bs.deleteBook(sc.nextInt());
                                break;

                            case 3:
                                System.out.print("Enter ID: ");
                                int id = sc.nextInt();

                                Book nb = bs.searchBook(id);
                                if (nb != null) {
                                    System.out.print("Enter new price: ");
                                    nb.setPrice(sc.nextDouble());
                                    bs.updateBook(nb);
                                } else {
                                    System.out.println("Not Found");
                                }
                                break;

                            case 4:
                                System.out.print("Enter ID: ");
                                System.out.println(bs.searchBook(sc.nextInt()));
                                break;

                            case 5:
                                break;
                        }

                        if (a == 5) break; 
                    }
                    break;

              
                case 2:
                    System.out.print("Enter Member ID: ");
                    int mid = sc.nextInt();

                    if (!m.isValidMember(mid)) {
                        System.out.println("Not Registered!");
                        break;
                    }

                    while (true) {
                        System.out.println("\n1.Issue 2.Return 3.Search 4.Logout");
                        int m1 = sc.nextInt();

                        switch (m1) {

                            case 1:
                                System.out.print("Enter Book ID: ");
                                m.issueBook(mid, sc.nextInt());
                                break;

                            case 2:
                                System.out.print("Enter Book ID: ");
                                m.returnBook(sc.nextInt());
                                break;

                            case 3:
                                System.out.print("Enter Book ID: ");
                                System.out.println(bs.searchBook(sc.nextInt()));
                                break;

                            case 4:
                                break;
                        }

                        if (m1 == 4) break;
                    }
                    break;

                
                case 3:
                    Member mem = new Member();

                    System.out.print("Enter Member ID: ");
                    mem.setMemberId(sc.nextInt());
                    sc.nextLine(); 

                    System.out.print("Enter Name: ");
                    mem.setMemberName(sc.nextLine());

                    System.out.print("Enter Phone: ");
                    mem.setPhoneNumber(sc.nextInt()); 
                    m.register(mem);
                    System.out.println("Registered!");
                    break;

                
                case 4:
                    System.exit(0);
            }
        }
    }
}