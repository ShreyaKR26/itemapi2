package com.example.itemapi2.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.itemapi2.model.Item;

@Repository
public class ItemRepository {

    private List<Item> items = new ArrayList<>();
        
    public Item addItem(Item item) {
        items.add(item);
        return item;
    }

    
    public Item getItemById(int id) {
        for (Item item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }
    public List<Item> getAllItems() {
    return items;
}


    public Object findById(Long id) {
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }
}
