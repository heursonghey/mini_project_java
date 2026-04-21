package utils;

import model.Product;
import model.ProductRespone;
import model.ProductRespone;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.ShownBorders;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;

public class TableRenderer {

    public static void displayTableProduct(ProductRespone response){

        if (response.getResults() == null || response.getResults().isEmpty()) {
            System.out.println("No data found!");
            return;
        }

        Table table = new Table(
                5,
                BorderStyle.CLASSIC,
                ShownBorders.ALL
        );

        // Header
        table.addCell("ID");
        table.addCell("Title");
        table.addCell("Release Date");
        table.addCell("Vote");
        table.addCell("Link");

        // Data
        for(Product product : response.getResults()){
            table.addCell(String.valueOf(product.getId()));
            table.addCell(product.getTitle());
            table.addCell(product.getRelease_date());
            table.addCell(String.format("%.1f", product.getVote_average()));
                table.addCell("https://www.themoviedb.org/movie/" + product.getId());
        }

        //  VERY IMPORTANT
        System.out.println(table.render());
    }
}