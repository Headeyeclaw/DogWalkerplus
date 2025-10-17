import java.util.Scanner;

public class DogWalkCompany {
    private int[] schedule;
    public DogWalkCompany()
    {
        schedule = new int[24];
    }
    public DogWalkCompany(int[] schedule)
    {
        this.schedule = schedule;
    }
    /**
     *the silly in the below combines the thingies to make it legible
     *
     * @return
     */

    public String toString()
    {
        String s = "";
        for (int i = 0; i < schedule.length; i++)
            s += i + " " + schedule[i] + "\n";
        return s;
    }

    /**
     * the thing below makes the program function with input yippee
     * @return
     */

    public int addDogs()
    {
        Scanner s = new Scanner(System.in);
        System.out.println("What hour?");
        int hour = s.nextInt();
        System.out.println("How many dogs?");
        int dogs = s.nextInt();
        schedule[hour] = dogs;
        return hour;
    }
    public int numAvailableDogs(int hour)
    {
        return schedule[hour];
    }
    public void updateDogs(int hour, int numberDogsWalked)
    {
        schedule[hour] -= numberDogsWalked;
    }

}


