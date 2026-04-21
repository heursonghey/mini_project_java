import model.Product;
import model.ProductRespone;
import service.ProductService;
import service.ProductServiceImpl;
import ui.UI;
import utils.TableRenderer;

import org.nocrala.tools.texttablefmt.Table;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.ShownBorders;

import java.util.Scanner;

public class App {

    private static final ProductService service = new ProductServiceImpl();
    private static final Scanner sc = new Scanner(System.in);

    private static int pageNumber = 1;
    private static String query;

    //  MOVIE DETAIL (TABLE VERSION)
    private static void showMovieDetail(ProductRespone response) {

        System.out.print("Enter movie ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // fix input bug

        Product selected = null;

        for (Product movie : response.getResults()) {
            if (movie.getId() == id) {  
                selected = movie;
                break;
            }
        }

        if (selected == null) {
            System.out.println(" Movie not found!");
            return;
        }

        while (true) {

            Table table = new Table(
                    2,
                    BorderStyle.CLASSIC,
                    ShownBorders.ALL
            );

            table.addCell("Field");
            table.addCell("Value");

            table.addCell("ID");
            table.addCell(String.valueOf(selected.getId()));

            table.addCell("Title");
            table.addCell(selected.getTitle());

            table.addCell("Release Date");
            table.addCell(selected.getRelease_date());

            table.addCell("Vote");
            table.addCell(String.format("%.1f", selected.getVote_average()));

            table.addCell("Link");
            table.addCell("https://www.themoviedb.org/movie/" + selected.getId());

            System.out.println(table.render());

            System.out.println("""
                    [b] Back
                    [e] Exit
                    """);

            System.out.print("Choose option: ");
            String op = sc.nextLine();

            switch (op.toLowerCase()) {
                case "b" -> {
                    return; // back to main table
                }
                case "e" -> {
                    System.out.println("Goodbye ");
                    System.exit(0);
                }
                default -> System.out.println(" Invalid option!");
            }
        }
    }
//    input the title
    private static void searchTitle(){
        System.out.print("Enter movie title: ");
        query = sc.nextLine();
        pageNumber = 1;
    }
    //  MAIN PROGRAM
    public static void main(String[] args) {

        UI ui= new UI();
        ui.moiveSearch();


        boolean backtoSearch = false;
        while (true) { // search loop

         searchTitle();
            backtoSearch=false;

            while (!backtoSearch) { // menu loop

                ProductRespone response = service.getTmdbRequest(query, pageNumber);

                TableRenderer.displayTableProduct(response);

                System.out.printf("Page %d / %d | Total Results: %d\n",
                        response.getPage(),
                        response.getTotal_pages(),
                        response.getTotal_results()
                );

                System.out.println("""
                        [n] Next Page
                        [p] Previous Page
                        [g] Go to Page
                        [md] Movie Detail
                        [b] Back (Search again)
                        [e] Exit
                        """);

                System.out.print("Choose an option: ");
                String op = sc.nextLine();

                switch (op.toLowerCase()) {

                    case "n" -> {
                        if (pageNumber < response.getTotal_pages()) pageNumber++;
                        else System.out.println(" Already last page!");
                    }

                    case "p" -> {
                        if (pageNumber > 1) pageNumber--;
                        else System.out.println("Already first page!");
                    }

                    case "g" -> {
                        System.out.print("Enter page: ");
                        int page = sc.nextInt();
                        sc.nextLine(); // fix
                        pageNumber = page;
                    }

                    case "md" -> showMovieDetail(response);

                    case "b" -> {
                        System.out.println(" Back to search...");
                        backtoSearch=true;
                    }

                    case "e" -> {
                        System.out.println("Goodbye ");
                        System.exit(0);

                    }

                    default -> System.out.println("Invalid option!");
                }
            }
        }
    }
}