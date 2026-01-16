package com.example.pwc2026.repository;

import com.example.pwc2026.model.Order;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Repository
public class OrderRepository {
    private static final String collection = "orders";
    private final Firestore db;

    public OrderRepository(Firestore db){
        this.db = db;
    }

    //query all orders
    public List<Order> findAll() throws ExecutionException, InterruptedException{
        ApiFuture<QuerySnapshot> future = db.collection(collection).get();
        List<QueryDocumentSnapshot> documents = future.get().getDocuments();
        List<Order> orders = new ArrayList<>();
        for(QueryDocumentSnapshot doc : documents){
            Order order = doc.toObject(Order.class);
            order.setId(doc.getId());
            orders.add(order);
        }
        return orders;
    }

    //query by userId
    public List<Order> findAllByUserId(String id) throws ExecutionException, InterruptedException{
        CollectionReference orders = db.collection(collection);
        ApiFuture<QuerySnapshot> future = orders.whereEqualTo("userId", id).get();
        List<QueryDocumentSnapshot> documents = future.get().getDocuments();
        List<Order> ordersList = new ArrayList<>();
        for(QueryDocumentSnapshot doc : documents){
            Order order = doc.toObject(Order.class);
            order.setId(doc.getId());
            ordersList.add(order);
        }
        return ordersList;
    }

    //query by orderId
    public Order findByOrderId(String id) throws ExecutionException, InterruptedException{
        DocumentSnapshot doc = db.collection(collection).document(id).get().get();
        if(doc.exists()){
            Order order = doc.toObject(Order.class);
            order.setId(doc.getId());
            return order;
        }
        return null;
    }

    //save new & update
    public boolean save(Order order) throws ExecutionException, InterruptedException{
        CollectionReference orders = db.collection(collection);
        if (order.getId() != null && !order.getId().isEmpty()) {
            return orders.document(order.getId()).set(order).get() != null;
        } else {
            DocumentReference ref = orders.document();
            order.setId(ref.getId());
            ref.set(order).get();
            return true;
        }
    }

    //delete
    public boolean delete(String id) throws ExecutionException, InterruptedException {
        DocumentReference docRef = db.collection(collection).document(id);
        if (!docRef.get().get().exists()) return true;
        ApiFuture<WriteResult> future = docRef.delete();
        WriteResult result = future.get();
        return result != null;
    }

}
