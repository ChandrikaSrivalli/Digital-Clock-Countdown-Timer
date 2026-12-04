
import java.time.*;
import java.time.format.*;
import java.util.*;

class Timer
{
    public static void digitalClock() throws InterruptedException
    {
        while(true)
        {
            LocalTime time = LocalTime.now();

            String formattedTime =
                time.format(DateTimeFormatter.ofPattern("HH:mm:ss"));

            System.out.print(formattedTime + "\r");

            Thread.sleep(1000);
        }
    }

    public static void countdownTimer() throws InterruptedException
    {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter countdown duration in seconds:");
        int seconds = s.nextInt();

        while(seconds >= 0)
        {
            int hours = seconds / 3600;
            int minutes = (seconds % 3600) / 60;
            int remainingSeconds = seconds % 60;

            System.out.printf("%02d:%02d:%02d\r",
                hours, minutes, remainingSeconds);

            Thread.sleep(1000);
            seconds--;
        }

        System.out.println("\nTime's up!");
    }

    public static void main(String args[]) throws InterruptedException
    {
        Scanner s = new Scanner(System.in);

        System.out.println("1. Digital Clock");
        System.out.println("2. Countdown Timer");
        System.out.println("Enter your choice:");

        int choice = s.nextInt();

        if(choice == 1)
        {
            digitalClock();
        }
        else if(choice == 2)
        {
            countdownTimer();
        }
        else
        {
            System.out.println("Invalid choice");
        }
    }
}
