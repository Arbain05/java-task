package com.example.simpleitemapi.service;

import com.example.simpleitemapi.exception.ItemNotFoundException;
import com.example.simpleitemapi.model.Item;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class ItemService {

    private final List<Item> items = new ArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    public Item addItem(Item item) {
        item.setId(idGenerator.getAndIncrement());
        items.add(item);
        return item;
    }

    public Item getItem(int id) {
        return items.stream()
                .filter(item -> item.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ItemNotFoundException("Item not found with id: " + id));
    }

    public List<Item> getAllItems() {
        return new ArrayList<>(items); // Return a copy to protect internal state
    }
}
