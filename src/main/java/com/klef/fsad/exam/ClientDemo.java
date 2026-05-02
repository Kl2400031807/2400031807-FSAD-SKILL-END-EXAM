package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.Scanner;
public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Insert Vehicle");
        System.out.println("2. Update Vehicle");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); 

        switch (choice) 
        {
            case 1:
                Session session = HibernateUtil.getSessionFactory().openSession();
                Transaction tx = session.beginTransaction();

                System.out.print("Enter Vehicle Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Description: ");
                String desc = sc.nextLine();

                System.out.print("Enter Status: ");
                String status = sc.nextLine();

                System.out.print("Enter Model: ");
                String model = sc.nextLine();

                System.out.print("Enter Price: ");
                double price = sc.nextDouble();

                Vehicle v = new Vehicle(
                        name,
                        desc,
                        new Date(),  
                        status,
                        model,
                        price
                );

                session.save(v);
                tx.commit();
                session.close();

                System.out.println("✅ Vehicle inserted successfully! ID = " + v.getId());
                break;

            case 2:
                Session session2 = HibernateUtil.getSessionFactory().openSession();
                Transaction tx2 = session2.beginTransaction();

                System.out.print("Enter Vehicle ID to update: ");
                int id = sc.nextInt();
                sc.nextLine();

                Vehicle vehicle = session2.get(Vehicle.class, id);

                if (vehicle != null) 
                {
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Status: ");
                    String newStatus = sc.nextLine();

                    vehicle.setName(newName);
                    vehicle.setStatus(newStatus);

                    session2.update(vehicle);

                    System.out.println("Vehicle updated successfully!");
                } 
                else 
                {
                    System.out.println(" Vehicle not found!");
                }

                tx2.commit();
                session2.close();
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}