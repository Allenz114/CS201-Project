import java.util.ArrayList;
import java.util.List;

public abstract class BookInfo implements AllBookInfo
{
    private final ArrayList<String> titles = new ArrayList<String>();
    private final ArrayList<String> authors = new ArrayList<String>();
    private final ArrayList<String> genres = new ArrayList<String>();
    private final ArrayList<BookType> bookTypes = new ArrayList<BookType>();
    private final ArrayList<Double> pagesAndMinutes = new ArrayList<Double>();
    private final ArrayList<Double> costs = new ArrayList<Double>();

    public BookInfo(String title, String author, String genre, BookType bookType, double pagesAndMinutes, double cost)
    {
        this.titles.add(title);
        this.authors.add(author);
        this.genres.add(genre);
        this.bookTypes.add(bookType);
        this.pagesAndMinutes.add(pagesAndMinutes);
        this.costs.add(cost);
    }

    public BookInfo()
    {

    }

    public ArrayList<String> getTitles()
    {
        return titles;
    }

    public ArrayList<String> getAuthors()
    {
        return authors;
    }

    public ArrayList<String> getGenres()
    {
        return genres;
    }

    public ArrayList<BookType> getBookTypes()
    {
        return bookTypes;
    }

    public ArrayList<Double> getPagesAndMinutes()
    {
        return pagesAndMinutes;
    }

    public ArrayList<Double> getCosts()
    {
        return costs;
    }

    public void numberBooksPerGenre(ArrayList<String> genreTypes, ArrayList<Integer> numberBooks) //returns the number of books in each genre
    {
        for (String genre : genres)
        {
            if (genreTypes.contains(genre))
            {
                numberBooks.set(genreTypes.indexOf(genre), numberBooks.get(genreTypes.indexOf(genre))+1);
            }
            else
            {
                genreTypes.add(genre);
                numberBooks.add(1);
            }
        }
    }

    public double getTotalCost() //total cost of all books
    {
        double sum = 0;
        for (double book : costs)
        {
            sum += book;
        }
        return sum;
    }

    public abstract double getCost(); //cost of either printed or audio books

    public void addBook(BookInfo book)
    {
        this.titles.add(book.getTitles().getFirst());
        this.authors.add(book.getAuthors().getFirst());
        this.genres.add(book.getGenres().getFirst());
        this.bookTypes.add(book.getBookTypes().getFirst());
        this.pagesAndMinutes.add(book.getPagesAndMinutes().getFirst());
        this.costs.add(book.getCost());
    }

    public void searchTitle(String title)
    {
        for (int i = 0; i < titles.size(); i++)
        {
            if (titles.get(i).equalsIgnoreCase(title) || titles.get(i).contains(title))
            {
                displayBookInfo(i);
            }
        }
    }

    public void searchAuthor(String author)
    {
        for (int i = 0; i < authors.size(); i++)
        {
            if (authors.get(i).equalsIgnoreCase(author))
            {
                displayBookInfo(i);
            }
        }
    }

    public void searchGenre(String genre)
    {
        for (int i = 0; i < genres.size(); i++)
        {
            if (genres.get(i).equalsIgnoreCase(genre))
            {
                displayBookInfo(i);
            }
        }
    }

    public void searchBookType(String bookType)
    {
        for (int i = 0; i < bookTypes.size(); i++)
        {
            if (BookType.valueOf(bookType) == bookTypes.get(i))
            {
                displayBookInfo(i);
            }
        }
    }

    public void displayBookInfo(int i)
    {
        if (bookTypes.get(i) == BookType.Printed)
        {
            System.out.println(start);
            System.out.printf(printed, getTitles().get(i), getAuthors().get(i), getGenres().get(i),
                    getBookTypes().get(i), getPagesAndMinutes().get(i), getCosts().get(i));
            System.out.println(start);
        }
        else
        {
            System.out.println(start);
            System.out.printf(audio, getTitles().get(i), getAuthors().get(i), getGenres().get(i),
                    getBookTypes().get(i),  getPagesAndMinutes().get(i), getCosts().get(i));
            System.out.println(start);
        }
    }
}
