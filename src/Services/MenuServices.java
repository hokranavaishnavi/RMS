package Services;

import Model.MenuItem;
import exception.AllException;

import java.util.ArrayList;
import java.util.List;

public class MenuServices {

    private List<MenuItem> menuItems = new ArrayList<>();

    // Create
    public void addMenuItem(MenuItem item) {
        // check duplicate
        for (MenuItem m : menuItems) {
            if (m.getId() == item.getId()) {
                throw new AllException.DuplicateEntryException("Menu item with id " + item.getId() + " already exists.");
            }
        }
        menuItems.add(item);
    }

    // Read
    public List<MenuItem> getAllMenuItems() {
        return menuItems;
    }

    // Update
    public void updateMenuItem(int id, MenuItem newItem) {
        boolean found = false;
        for (int i = 0; i < menuItems.size(); i++) {
            if (menuItems.get(i).getId() == id) {
                menuItems.set(i, newItem);
                found = true;
                break;
            }
        }
        if (!found) {
            throw new AllException.ResourceNotFoundException("Menu item with id " + id + " not found.");
        }
    }

    // Delete
    public void deleteMenuItem(int id) {
        boolean removed = menuItems.removeIf(m -> m.getId() == id);
        if (!removed) {
            throw new AllException.ResourceNotFoundException("Menu item with id " + id + " not found.");
        }
    }
}
