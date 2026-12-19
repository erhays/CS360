package edu.snhu.wareforce.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import edu.snhu.wareforce.data.entity.Item;

@Dao
public interface ItemDao {

    // Get a single item
    @Query("SELECT * FROM items WHERE id = :id")
    LiveData<Item> getItem(long id);

    // Get static item
    @Query("SELECT * FROM items WHERE id = :id")
    Item getStaticItem(long id);

    // Get low items
    @Query("SELECT * FROM items WHERE quantity <= reorder_amount") List<Item> getLowItems();

    // Get all items
    @Query("SELECT * FROM items") List<Item> getItemsList();

    // Get all items (LiveData)
    @Query("SELECT * FROM items ORDER BY name DESC")
    LiveData<List<Item>> getAllItems();

    // Add a new item
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    long addItem(Item item);

    // Update item data
    @Update
    void updateItem(Item item);

    // Remove existing item
    @Delete
    void deleteItem(Item item);

}
