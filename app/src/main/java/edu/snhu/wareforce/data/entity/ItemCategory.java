package edu.snhu.wareforce.data.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "categories", indices = @Index(value = "name", unique = true))
public class ItemCategory {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private Long categoryId;

    @NonNull
    @ColumnInfo(name = "name")
    private String categoryName;

    // Constructor
    public ItemCategory() {
        this.categoryName = "";
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    @NonNull
    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(@NonNull String categoryName) {
        this.categoryName = categoryName;
    }
}
