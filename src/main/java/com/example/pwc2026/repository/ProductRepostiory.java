package com.example.pwc2026.repository;

import com.example.pwc2026.model.Product;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Repository
public class ProductRepostiory {

    private static final String collection = "products";
    private final Firestore db;

    public ProductRepostiory(Firestore db){
        this.db = db;
    }

    //query all prodcuts
    public List<Product> findAll() throws ExecutionException, InterruptedException{
        ApiFuture<QuerySnapshot> future = db.collection(collection).get();
        List<QueryDocumentSnapshot> documents = future.get().getDocuments();
        List<Product> products = new ArrayList<>();
        for(QueryDocumentSnapshot doc : documents){
            Product product = doc.toObject(Product.class);
            product.setId(doc.getId());
            products.add(product);
        }
        return products;
    }

    //query based on id
    public Product findById(String id) throws ExecutionException, InterruptedException{
        DocumentSnapshot doc = db.collection(collection).document(id).get().get();
        if(doc.exists()){
            Product product = doc.toObject(Product.class);
            product.setId(doc.getId());
            return product;
        }
        return null;
    }

    //add new&update
    public boolean save(Product product) throws ExecutionException, InterruptedException{
        CollectionReference products = db.collection(collection);

        if (product.getId() != null && !product.getId().isEmpty()){
            //update
            ApiFuture<WriteResult> future = products.document(product.getId()).set(product);
            WriteResult result = future.get();
            return result != null;
        } else {
            //add new
            ApiFuture<DocumentReference> future = products.add(product);
            DocumentReference docRef = future.get();
            if(docRef != null){
                product.setId(docRef.getId());
                return true;
            } else {
                return false;
            }

        }
    }

    //delete
    public boolean delete(String id) throws ExecutionException, InterruptedException{
        //check if the product exists
        DocumentReference docRef = db.collection(collection).document(id);
        if(!docRef.get().get().exists()) {
            //doesnt exist -> success
            return true;
        }

        ApiFuture<WriteResult> future = db.collection(collection).document(id).delete();
        WriteResult result = future.get();
        return result != null;
    }
}
