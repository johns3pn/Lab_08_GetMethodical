import java.util.Scanner;

public class FavNumbers
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        int favoriteInt;
        double favoriteDouble;

        favoriteInt = SafeInput.getInt(in, "Enter your favorite integer");

        favoriteDouble = SafeInput.getDouble(in, "Enter your favorite decimal number");

        System.out.println();

        System.out.println("Favorite Integer: " + favoriteInt);
        System.out.println("Favorite Double: " + favoriteDouble);
    }
}
