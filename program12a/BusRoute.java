import java.util.*;

public class BusRoute
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        LinkedList<String> route = new LinkedList<>();

        int choice, pos;
        String stop;

        do
        {
            System.out.println("\n--- BUS ROUTE MANAGEMENT ---");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Position");
            System.out.println("4. Remove by Name");
            System.out.println("5. Remove by Position");
            System.out.println("6. Search Stop");
            System.out.println("7. Display Route");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice)
            {
                case 1:
                    System.out.print("Enter bus stop: ");
                    stop = sc.nextLine();

                    route.addFirst(stop);
                    System.out.println("Stop added successfully.");
                    break;

                case 2:
                    System.out.print("Enter bus stop: ");
                    stop = sc.nextLine();

                    route.addLast(stop);
                    System.out.println("Stop added successfully.");
                    break;

                case 3:
                    System.out.print("Enter bus stop: ");
                    stop = sc.nextLine();

                    System.out.print("Enter position: ");
                    pos = sc.nextInt();

                    if(pos >= 1 && pos <= route.size() + 1)
                    {
                        route.add(pos - 1, stop);
                        System.out.println("Stop added successfully.");
                    }
                    else
                    {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 4:
                    System.out.print("Enter stop name to remove: ");
                    stop = sc.nextLine();

                    if(route.remove(stop))
                        System.out.println("Stop removed successfully.");
                    else
                        System.out.println("Stop not found.");
                    break;

                case 5:
                    System.out.print("Enter position to remove: ");
                    pos = sc.nextInt();

                    if(pos >= 1 && pos <= route.size())
                    {
                        route.remove(pos - 1);
                        System.out.println("Stop removed successfully.");
                    }
                    else
                    {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 6:
                    System.out.print("Enter stop to search: ");
                    stop = sc.nextLine();

                    if(route.contains(stop))
                        System.out.println("Bus stop found.");
                    else
                        System.out.println("Bus stop not found.");
                    break;

                case 7:
                    System.out.println("Complete Bus Route:");

                    if(route.isEmpty())
                    {
                        System.out.println("No bus stops available.");
                    }
                    else
                    {
                        for(String s : route)
                        {
                            System.out.println(s);
                        }
                    }
                    break;

                case 8:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while(choice != 8);

        sc.close();
    }
}
