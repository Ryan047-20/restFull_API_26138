package com.example.question3_menu_api.Controller;

import com.example.question3_menu_api.model.MenuItem;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private List<MenuItem> menu = new ArrayList<>();

    public MenuController() {
        // 8 sample items across categories
        menu.add(new MenuItem(1L, "pizza", "hawaian pizza", 6.99, "Appetizer", true));
        menu.add(new MenuItem(2L, "French Fries", "Crispy fries with salt", 3.49, "Appetizer", true));
        menu.add(new MenuItem(3L, "Beef Burger", "Beef burger with cheese", 8.99, "Main Course", true));
        menu.add(new MenuItem(4L, "Pasta Alfredo", "Creamy Alfredo pasta", 9.50, "Main Course", false));
        menu.add(new MenuItem(5L, "Chocolate Cake", "Rich chocolate slice", 4.99, "Dessert", true));
        menu.add(new MenuItem(6L, "Ice Cream", "Vanilla ice cream scoop", 2.99, "Dessert", true));
        menu.add(new MenuItem(7L, "Orange Juice", "Fresh orange juice", 2.50, "Beverage", true));
        menu.add(new MenuItem(8L, "Coffee", "Hot black coffee", 1.99, "Beverage", false));
    }

    // GET /api/menu - get all menu items
    @GetMapping
    public List<MenuItem> getAllMenuItems() {
        return menu;
    }

    // GET /api/menu/{id} - get specific item
    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getMenuItemById(@PathVariable Long id) {
        for (MenuItem item : menu) {
            if (item.getId().equals(id)) {
                return ResponseEntity.ok(item);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // GET /api/menu/category/{category} - get by category
    @GetMapping("/category/{category}")
    public List<MenuItem> getByCategory(@PathVariable String category) {
        List<MenuItem> result = new ArrayList<>();
        for (MenuItem item : menu) {
            if (item.getCategory().equalsIgnoreCase(category)) {
                result.add(item);
            }
        }
        return result;
    }

    // GET /api/menu/available?available=true - get only available items
    @GetMapping("/available")
    public List<MenuItem> getAvailable(@RequestParam boolean available) {
        List<MenuItem> result = new ArrayList<>();
        for (MenuItem item : menu) {
            if (item.isAvailable() == available) {
                result.add(item);
            }
        }
        return result;
    }

    // GET /api/menu/search?name={name} - search by name
    @GetMapping("/search")
    public List<MenuItem> searchByName(@RequestParam String name) {
        List<MenuItem> result = new ArrayList<>();
        for (MenuItem item : menu) {
            if (item.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(item);
            }
        }
        return result;
    }

    // POST /api/menu - add new menu item
    @PostMapping
    public ResponseEntity<MenuItem> addMenuItem(@RequestBody MenuItem item) {
        menu.add(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    // PUT /api/menu/{id}/availability - toggle availability
    @PutMapping("/{id}/availability")
    public ResponseEntity<MenuItem> toggleAvailability(@PathVariable Long id) {
        for (MenuItem item : menu) {
            if (item.getId().equals(id)) {
                item.setAvailable(!item.isAvailable());
                return ResponseEntity.ok(item);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // DELETE /api/menu/{id} - remove item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable Long id) {
        for (MenuItem item : menu) {
            if (item.getId().equals(id)) {
                menu.remove(item);
                return ResponseEntity.noContent().build();
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
