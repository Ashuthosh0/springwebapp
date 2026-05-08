package com.spring.webApp.service;

import com.spring.webApp.model.Product;
import com.spring.webApp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
//    List<Product> products = new ArrayList<>(Arrays.asList(
//        new Product(1,"shoes",67),
//        new Product(2,"phone",78),
//        new Product(3,"laptop",65)
//    ));

    @Autowired
    ProductRepo productrepo;

    public List<Product> getAllProducts(){
        return productrepo.findAll();
    }
    public Product getProductById(int id) {
//        Product res = null;
//        for (Product x : products) {
//            if (x.getProdId() == id) {
//                 res = x;
//            }
//        }
//        return res;
       return productrepo.findById(id).orElse(new Product());
    }

    public void addProduct(Product prod){
//        products.add(prod);
//        return products;
         productrepo.save(prod);
    }

    public Product updateProduct(Product prod){
////        int index =-1;
//        for(int i=0;i<products.size();i++){
//            if(products.get(i).getProdId() == prod.getProdId()){
//                products.set(i,prod);
//                break;
//            }
//        }
//        return products;
        return productrepo.save(prod);
    }

    public void deleteProductById(int id){
//        for(int i=0;i<products.size();i++){
//            if(products.get(i).getProdId()==id) {
//                products.remove(i);
//                break;
//            }
//        }
//        return products;
            productrepo.deleteById(id);
    }


}
