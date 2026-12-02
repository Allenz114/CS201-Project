public class PrintedBook extends BookInfo
{
    private int totalPages;

    public PrintedBook(String title, String author, String genre, BookType bookType, double pagesAndMinutes, double cost)
    {
        super(title, author, genre, bookType, pagesAndMinutes, cost);
        totalPages += (int)pagesAndMinutes;
    }

    public PrintedBook()
    {

    }

    public int getTotalPages() //total pages
    {
        return totalPages;
    }

    public double averagePage() //average page
    {
        return (double)totalPages / getTitles().size();
    }

    public double getCost() //total cost of printed books
    {
        return totalPages * 0.5;
    }

    public void showLastThreeBooks() //display last three printed books stored
    {
        System.out.println(start);
        for (int i = getTitles().size()-1; i > getTitles().size()-4; i--)
        {
            System.out.printf(printed, getTitles().get(i), getAuthors().get(i), getGenres().get(i),
                    getBookTypes().get(i), getPagesAndMinutes().get(i), getCosts().get(i));
            System.out.println(lineBreak);
        }
        System.out.println(start);
    }

    public void addBook(PrintedBook book)
    {
        super.addBook(book);
        totalPages += book.getTotalPages();
    }
}
