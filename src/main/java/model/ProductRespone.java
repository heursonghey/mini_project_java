package model;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProductRespone {
    private int page;
    private List<Product> results;
    private int total_pages;
    private int total_results;

}
