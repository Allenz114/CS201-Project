import java.io.File;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class Main
{
    public static ArrayList<BookInfo> readFile(Scanner scan, ArrayList<BookInfo> library) //read book info from text
    {
        ArrayList<BookInfo> books = new ArrayList<>(List.of(new PrintedBook(), new AudioBook()));
        while (true)
        {
            try
            {
                System.out.print("Please input the path of a .csv file: ");
                File csvFile = new File(scan.nextLine());
                Scanner readFile = new Scanner(csvFile);
                readFile.nextLine(); //skip category line

                while (readFile.hasNextLine()) //read book info from text
                {
                    String[] text = readFile.nextLine().split(",");
                    if (text[3].equalsIgnoreCase("Printed")) //printed book
                    {
                        PrintedBook pb = new PrintedBook(text[0], text[1], text[2],
                                BookType.valueOf(text[3]), Double.parseDouble(text[4]), Double.parseDouble(text[6]));
                        ((PrintedBook)books.getFirst()).addBook(pb);
                        library.add(pb);
                    }
                    else //audio book
                    {
                        AudioBook ab = new AudioBook(text[0], text[1], text[2],
                                BookType.valueOf(text[3]), Double.parseDouble(text[5]), Double.parseDouble(text[6]));
                        ((AudioBook) books.getLast()).addBook(ab);
                        library.add(ab);
                    }
                }
                System.out.println("Finished reading!");
                break;
            }
            catch (Exception e)
            {
                //System.out.println(e.getMessage());
                System.out.println("Invalid path");
            }
        }
        return books;
    }

    public static void sortTitle(List<BookInfo> library, boolean reverse) //sort by titles
    {
        BookInfo temp;
        for (int i = 0; i < library.size(); i++)
        {
            for (int j = i; j < library.size(); j++)
            {
                if (library.get(i).getTitles().getFirst().compareToIgnoreCase(library.get(j).getTitles().getFirst()) > 0)
                // if ith object is more behind in the alphabet
                {
                    temp = library.get(j);
                    library.set(j, library.get(i));
                    library.set(i, temp);
                }
            }
        }
        if (reverse)
        {
            Collections.reverse(library);
        }
        System.out.println("Finished sorting! Press 4 in the main menu to display");
    }

    public static void sortAuthor(List<BookInfo> library, boolean reverse) //sort by titles
    {
        BookInfo temp;
        for (int i = 0; i < library.size(); i++)
        {
            for (int j = i; j < library.size(); j++)
            {
                if (library.get(i).getAuthors().getFirst().compareToIgnoreCase(library.get(j).getAuthors().getFirst()) > 0)
                // if ith object is more behind in the alphabet
                {
                    temp = library.get(j);
                    library.set(j, library.get(i));
                    library.set(i, temp);
                }
            }
        }
        if (reverse)
        {
            Collections.reverse(library);
        }
        System.out.println("Finished sorting! Press 4 in the main menu to display");
    }

    public static void sortGenre(List<BookInfo> library, boolean reverse) //sort by titles
    {
        BookInfo temp;
        for (int i = 0; i < library.size(); i++)
        {
            for (int j = i; j < library.size(); j++)
            {
                if (library.get(i).getGenres().getFirst().compareToIgnoreCase(library.get(j).getGenres().getFirst()) > 0)
                // if ith object is more behind in the alphabet
                {
                    temp = library.get(j);
                    library.set(j, library.get(i));
                    library.set(i, temp);
                }
            }
        }
        if (reverse)
        {
            Collections.reverse(library);
        }
        System.out.println("Finished sorting! Press 4 in the main menu to display");
    }

    public static void sortBookType(List<BookInfo> library, boolean reverse) //sort by titles
    {
        BookInfo temp;
        for (int i = 0; i < library.size(); i++)
        {
            for (int j = i; j < library.size(); j++)
            {
                if (library.get(i).getBookTypes().getFirst().toString().compareToIgnoreCase(library.get(j).getBookTypes().getFirst().toString()) > 0)
                // if ith object is more behind in the alphabet
                {
                    temp = library.get(j);
                    library.set(j, library.get(i));
                    library.set(i, temp);
                }
            }
        }
        if (reverse)
        {
            Collections.reverse(library);
        }
        System.out.println("Finished sorting! Press 4 in the main menu to display");
    }

    public static void sortCost(List<BookInfo> library, boolean reverse) //sort by titles
    {
        BookInfo temp;
        for (int i = 0; i < library.size(); i++)
        {
            for (int j = i; j < library.size(); j++)
            {
                if (library.get(i).getCosts().getFirst() > library.get(j).getCosts().getFirst())
                // if ith object is more behind in the alphabet
                {
                    temp = library.get(j);
                    library.set(j, library.get(i));
                    library.set(i, temp);
                }
            }
        }
        if (reverse)
        {
            Collections.reverse(library);
        }
        System.out.println("Finished sorting! Press 4 in the main menu to display");
    }

    public static void saveFile(Scanner scan, List<BookInfo> library) //save files
    {
        String file = scan.nextLine();
        try
        {
            PrintWriter writer = new PrintWriter(file);
            writer.println("Title,Author,Genre,BookType,Pages,Duration_Minutes,Cost");
            for (BookInfo book : library)
            {
                if (book.getBookTypes().getFirst() == BookType.Printed)
                {
                    writer.printf("%s,%s,%s,%s,%s,null,%.2f\n", book.getTitles().getFirst(),
                            book.getAuthors().getFirst(), book.getGenres().getFirst(),
                            book.getBookTypes().getFirst(), book.getPagesAndMinutes().getFirst(),
                            book.getCosts().getFirst());
                }
                else
                {
                    writer.printf("%s,%s,%s,%s,null,%s,%.2f\n", book.getTitles().getFirst(),
                            book.getAuthors().getFirst(), book.getGenres().getFirst(),
                            book.getBookTypes().getFirst(), book.getPagesAndMinutes().getFirst(),
                            book.getCosts().getFirst());
                }
            }
            writer.close();
        }
        catch (Exception e)
        {
            System.out.println("Invalid path");
        }
        System.out.println("Finished Saving");
    }

    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);
        boolean keepRunning = true;

        ArrayList<BookInfo> library = new ArrayList<BookInfo>();
        ArrayList<String> genreTypes = new ArrayList<String>();
        ArrayList<Integer> numberBooks = new ArrayList<Integer>();

        ArrayList<BookInfo> books = readFile(scan, library);

        while (keepRunning)
        {
            System.out.println(UI.start);
            System.out.println(UI.mainMenu);
            System.out.println(UI.start);
            switch (scan.nextLine())
            {
                case "1": //add one book
                    System.out.println("Please enter the same format of words in the csv file: ");
                    try
                    {
                        String[] text = scan.nextLine().split(",");
                        if (text[3].equalsIgnoreCase("Printed")) //printed book
                        {
                            PrintedBook pb = new PrintedBook(text[0], text[1], text[2],
                                    BookType.valueOf(text[3]), Double.parseDouble(text[4]), Double.parseDouble(text[6]));
                            books.getFirst().addBook(pb);
                            library.add(pb);
                        }
                        else //audio book
                        {
                            AudioBook ab = new AudioBook(text[0], text[1], text[2],
                                    BookType.valueOf(text[3]), Double.parseDouble(text[5]), Double.parseDouble(text[6]));
                            books.getLast().addBook(ab);
                            library.add(ab);
                        }
                    }
                    catch (Exception e)
                    {
                        System.out.println("Invalid format");
                    }
                    break;

                case "2": //search books
                    System.out.println(UI.start);
                    System.out.println(UI.searchMenu);
                    System.out.println(UI.start);

                    String input;
                    switch (scan.nextLine())
                    {
                        case "1": //search by title
                            System.out.println("Please enter the title: ");
                            input = scan.nextLine();
                            for (BookInfo book : library)
                            {
                                book.searchTitle(input);
                            }
                            break;
                        case "2": //search by author
                            System.out.println("Please enter the author: ");
                            input = scan.nextLine();
                            for (BookInfo book : library)
                            {
                                book.searchAuthor(input);
                            }
                            break;
                        case "3": //search by genre
                            System.out.println("Please enter the genre: ");
                            input = scan.nextLine();
                            for (BookInfo book : library)
                            {
                                book.searchGenre(input);
                            }
                            break;
                        case "4": //search by book type
                            System.out.println("Please enter the book type: ");
                            input = scan.nextLine();
                            for (BookInfo book : library)
                            {
                                book.searchBookType(input);
                            }
                            break;
                        default:
                            System.out.println("Invalid input");
                            break;
                    }
                    break;

                case "3": //sort books
                    System.out.println(UI.start);
                    System.out.println(UI.sortMenu);
                    System.out.println(UI.start);

                    switch (scan.nextLine())
                    {
                        case "1": //sort by title
                            System.out.println(UI.start);
                            System.out.println(UI.adOrder);
                            System.out.println(UI.start);

                            switch (scan.nextLine())
                            {
                                case "1": //sort by ascending order
                                    sortTitle(library, false);
                                    break;
                                case "2": //sort by descending order
                                    sortTitle(library, true);
                                    break;
                                default:
                                    System.out.println("Invalid input");
                                    break;
                            }
                            break;
                        case "2": //sort by author
                            System.out.println(UI.start);
                            System.out.println(UI.adOrder);
                            System.out.println(UI.start);

                            switch (scan.nextLine())
                            {
                                case "1": //sort by ascending order
                                    sortAuthor(library, false);
                                    break;
                                case "2": //sort by descending order
                                    sortAuthor(library, true);
                                    break;
                                default:
                                    System.out.println("Invalid input");
                                    break;
                            }
                            break;
                        case "3": //sort by genre
                            System.out.println(UI.start);
                            System.out.println(UI.adOrder);
                            System.out.println(UI.start);

                            switch (scan.nextLine())
                            {
                                case "1": //sort by ascending order
                                    sortGenre(library, false);
                                    break;
                                case "2": //sort by descending order
                                    sortGenre(library, true);
                                    break;
                                default:
                                    System.out.println("Invalid input");
                                    break;
                            }
                            break;
                        case "4": //sort by book type
                            System.out.println(UI.start);
                            System.out.println(UI.adOrder);
                            System.out.println(UI.start);

                            switch (scan.nextLine())
                            {
                                case "1": //sort by ascending order
                                    sortBookType(library, false);
                                    break;
                                case "2": //sort by descending order
                                    sortBookType(library, true);
                                    break;
                                default:
                                    System.out.println("Invalid input");
                                    break;
                            }
                            break;
                        case "5": //sort by cost
                            System.out.println(UI.start);
                            System.out.println(UI.adOrder);
                            System.out.println(UI.start);

                            switch (scan.nextLine())
                            {
                                case "1": //sort by ascending order
                                    sortCost(library, false);
                                    break;
                                case "2": //sort by descending order
                                    sortCost(library, true);
                                    break;
                                default:
                                    System.out.println("Invalid input");
                                    break;
                            }
                            break;
                        default:
                            System.out.println("Invalid input");
                            break;
                    }
                    break;

                case "4": //display status
                    for (BookInfo book : library)
                    {
                        book.showAllBooks();
                    }
                    System.out.println(UI.lineBreak);
                    System.out.printf("Total cost: %.2f\n", books.getFirst().getTotalCost() + books.getLast().getTotalCost());
                    System.out.printf("Print cost: %.2f\n", books.getFirst().getCost());
                    System.out.printf("Audio cost: %.2f\n", books.getLast().getCost());
                    System.out.println("Total pages: " + ((PrintedBook)books.getFirst()).getTotalPages());
                    System.out.printf("Average pages: %.2f\n", ((PrintedBook)books.getFirst()).averagePage());
                    System.out.println("Total minutes: " + ((AudioBook)books.getLast()).getDuration());
                    System.out.printf("Average minutes: %.2f\n", ((AudioBook)books.getLast()).averageDuration());
                    System.out.println(UI.start);
                    break;

                case "5": //save data
                    System.out.println("Please enter the path: ");
                    saveFile(scan, library);
                    break;

                case "6": //load data
                    library = new ArrayList<BookInfo>();
                    books = readFile(scan, library);
                    break;

                case "7": //review last three printed books
                    ((PrintedBook)books.getFirst()).showLastThreeBooks();
                    break;
                case "8": //review last three audio books
                    ((AudioBook)books.getLast()).showLastThreeBooks();
                    break;
                case "9": //number of books per genre
                    System.out.println(UI.start);
                    System.out.println(UI.displayNumberGenresHeader);
                    for (BookInfo book : library)
                    {
                        book.numberBooksPerGenre(genreTypes, numberBooks);
                    }

                    for (int i = 0; i < genreTypes.size(); i++)
                    {
                        System.out.printf(UI.displayNumberGenres, genreTypes.get(i) + ":", numberBooks.get(i));
                    }

                    System.out.println(UI.start);
                    break;
                case "0": //exit
                    System.out.println("Program exited.");
                    keepRunning = false;
                    break;
                default:
                    System.out.println("Invalid input");
                    break;

            }
        }
    }
}