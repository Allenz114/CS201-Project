public class AudioBook extends BookInfo
{
    private double duration;

    public AudioBook(String title, String author, String genre, BookType bookType, double pagesAndMinutes, double cost)
    {
        super(title, author, genre, bookType, pagesAndMinutes, cost);
        duration += pagesAndMinutes;
    }

    public AudioBook()
    {

    }

    public double getDuration() //total minutes of audio books
    {
        return duration;
    }

    public double averageDuration() //average minutes per audio book
    {
        return duration / getTitles().size();
    }

    public double getCost() //total cost of audio books
    {
        return duration * 0.25;
    }

    public void showLastThreeBooks() //display the last three audio books stored
    {
        System.out.println(start);
        for (int i = getTitles().size()-1; i > getTitles().size()-4; i--)
        {
            System.out.printf(audio, getTitles().get(i), getAuthors().get(i), getGenres().get(i),
                    getBookTypes().get(i),  getPagesAndMinutes().get(i), getCosts().get(i));
            System.out.println(lineBreak);
        }
        System.out.println(start);
    }

    public void addBook(AudioBook book)
    {
        super.addBook(book);
        duration += book.getDuration();
    }
}
