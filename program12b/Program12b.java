import java.util.*;

class Student
{
    String USN, Name, Branch;
    double CGPA;

    Student(String u, String n, String b, double c)
    {
        USN = u;
        Name = n;
        Branch = b;
        CGPA = c;
    }

    void display()
    {
        System.out.println(USN + " " + Name + " " + Branch + " " + CGPA);
    }
}

public class Program12b
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> list = new ArrayList<Student>();
        HashMap<String, Student> map = new HashMap<String, Student>();

        int ch;
        String usn;

        do
        {
            System.out.println("\n1.Register Student");
            System.out.println("2.Search Student");
            System.out.println("3.Remove Student");
            System.out.println("4.Display Students");
            System.out.println("5.Exit");

            System.out.println("Enter choice:");
            ch = sc.nextInt();
            sc.nextLine();

            switch(ch)
            {
                case 1:
                    System.out.println("Enter USN:");
                    usn = sc.nextLine();

                    if(map.containsKey(usn))
                    {
                        System.out.println("Student already registered");
                        break;
                    }

                    System.out.println("Enter Name:");
                    String name = sc.nextLine();

                    System.out.println("Enter Branch:");
                    String branch = sc.nextLine();

                    System.out.println("Enter CGPA:");
                    double cgpa = sc.nextDouble();

                    Student s = new Student(usn, name, branch, cgpa);

                    list.add(s);
                    map.put(usn, s);

                    System.out.println("Student registered successfully");
                    break;

                case 2:
                    System.out.println("Enter USN:");
                    usn = sc.nextLine();

                    if(map.containsKey(usn))
                    {
                        map.get(usn).display();
                    }
                    else
                        System.out.println("Student not found");
                    break;

                case 3:
                    System.out.println("Enter USN:");
                    usn = sc.nextLine();

                    if(map.containsKey(usn))
                    {
                        Student st = map.remove(usn);
                        list.remove(st);
                        System.out.println("Student removed");
                    }
                    else
                        System.out.println("Student not found");
                    break;

                case 4:
                    System.out.println("Student Records:");

                    Iterator<Student> i = list.iterator();

                    while(i.hasNext())
                    {
                        i.next().display();
                    }
                    break;

                case 5:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(ch != 5);

        sc.close();
    }
}
