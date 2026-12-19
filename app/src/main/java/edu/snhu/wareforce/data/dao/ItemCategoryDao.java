package edu.snhu.wareforce.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import edu.snhu.wareforce.data.entity.ItemCategory;

@Dao
public interface ItemCategoryDao {

    // Get all categories
    @Query("SELECT * FROM categories ORDER BY name ASC")
    LiveData<List<ItemCategory>> getAllCategories();

    // Add a category
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    long addCategory(ItemCategory category);

    // Remove category
    @Delete
    void deleteCategory(ItemCategory category);
}
