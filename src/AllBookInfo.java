import java.util.ArrayList;

public interface AllBookInfo extends UI
{
    ArrayList<String> getTitles();
    ArrayList<String> getAuthors();
    ArrayList<String> getGenres();
    ArrayList<BookType> getBookTypes();
    ArrayList<Double> getPagesAndMinutes();
    ArrayList<Double> getCosts();

    default void showAllBooks() //display details of all books
    {
        System.out.println(start);

        for (int i = 0; i < getTitles().size(); i++)
        {
            if (getBookTypes().get(i).equals(BookType.Printed))
            {
                System.out.printf(printed, getTitles().get(i), getAuthors().get(i), getGenres().get(i),
                        getBookTypes().get(i), getPagesAndMinutes().get(i), getCosts().get(i));
            }
            else
            {
                System.out.printf(audio, getTitles().get(i), getAuthors().get(i), getGenres().get(i),
                        getBookTypes().get(i),  getPagesAndMinutes().get(i), getCosts().get(i));
            }
        }
        System.out.println(start);
    }

    void numberBooksPerGenre(ArrayList<String> genreTypes, ArrayList<Integer> numberBooks); //returns the number of books in each genre

    double getTotalCost(); //total cost of all books
}
