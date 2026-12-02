public interface UI
{
    public String start = """
            ==========================================================
            """;

    public String lineBreak = """
            +++++++++++++++++++++++++++++++++++++++++++++++++++++++++
            """;

    public String printed = """
            | Title:                  %30s |
            | Author:                 %30s |
            | Genre:                  %30s |
            | Book Type:              %30s |
            | Pages:                  %30s |
            | Cost:                   %30.2f |
            """;

    public String audio = """
            | Title:                  %30s |
            | Author:                 %30s |
            | Genre:                  %30s |
            | Book Type:              %30s |
            | Minutes:                %30s |
            | Cost:                   %30.2f |
            """;

    public String mainMenu = """
            | Press                                                  |
            | 1 for add one book                                     |
            | 2 for search books                                     |
            | 3 for sort books                                       |
            | 4 for display status                                   |
            | 5 for save data                                        |
            | 6 for load data                                        |
            | 7 for review last three printed books                  |
            | 8 for review last three audio books                    |
            | 9 for number of books per genre                        |
            | 0 for exit                                             |
            """;

    public String searchMenu = """
            | Press                                                  |
            | 1 to search by title                                   |
            | 2 to search by author                                  |
            | 3 to search by genre                                   |
            | 4 to search by book type                               |
            """;

    public String sortMenu = """
            | Press                                                  |
            | 1 to sort by title                                     |
            | 2 to sort by author                                    |
            | 3 to sort by genre                                     |
            | 4 to sort by book type                                 |
            | 5 to sort by cost                                      |
            """;

    public String adOrder = """
            | Press                                                  |
            | 1 to sort by ascending order                           |
            | 2 to sort by descending order                          |
            """;

    public String displayNumberGenresHeader = """
            | Genre                                           Number |
            """;

    public String displayNumberGenres = """
            | %-50s%4d |
            """;
}