package org.hb.pack;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainApp {
    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Employee emp = new Employee();
        emp.setId(3);
        emp.setName("Somu");
        session.save(emp);
        tx.commit();
        session.close();
        System.out.println("Data inserted successfully!");
    }
}