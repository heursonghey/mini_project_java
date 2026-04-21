package service;

import model.Product;
import model.ProductRespone;

import java.util.List;

public interface ProductService {


    public ProductRespone getTmdbRequest(String query, int page);




}