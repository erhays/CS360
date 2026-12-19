package edu.snhu.wareforce.data.entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.text.NumberFormat;
import java.util.Locale;

/***************************************************
 * This class holds the data for each item object
 * in the inventory. Partial implementation is
 * required to mockup the InventoryList screen
 **************************************************/

@Entity(tableName = "items")
public class Item {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private long itemId;

    @NonNull
    @ColumnInfo(name = "name")
    private String itemName = "";

    @ColumnInfo(name = "category")
    private String itemCategory;

    @ColumnInfo(name = "sku")
    private String itemSku;

    @ColumnInfo(name = "quantity")
    private int itemQuantity = 0; // Defaults to 0

    @ColumnInfo(name = "reorder_amount")
    private int lowThreshold = 10; // Set default value to 10

    @ColumnInfo(name = "cost")
    private float itemCost;

    // Default constructor
    public Item() {
    }

    // Parameterized constructor, ignored by Room
    @Ignore
    public Item(@NonNull String name, String category, String sku, int quantity, int low, float cost) {
        itemName = name;
        itemCategory = category;
        itemSku = sku;
        itemQuantity = quantity;
        lowThreshold = low;
        itemCost = cost;
    }

    public long getItemId() {
        return itemId;
    }

    public void setItemId(long itemId) {
        this.itemId = itemId;
    }

    @NonNull
    public String getItemName() {
        return itemName;
    }

    public void setItemName(@NonNull String itemName) {
        this.itemName = itemName;
    }

    public String getItemCategory() {
        return itemCategory;
    }

    public void setItemCategory(String itemCategory) {
        this.itemCategory = itemCategory;
    }

    public int getItemQuantity() {
        return itemQuantity;
    }

    public void setItemQuantity(int itemQuantity) {
        this.itemQuantity = Math.max(0, itemQuantity); // Prevents negative quantities
    }

    public int getLowThreshold() {
        return lowThreshold;
    }

    public void setLowThreshold(int lowThreshold) {
        this.lowThreshold = lowThreshold;
    }

    public String getItemSku() {
        return itemSku;
    }

    public void setItemSku(String itemSku) {
        this.itemSku = itemSku;
    }

    public float getItemCost() {
        return itemCost;
    }

    public void setItemCost(float itemCost) {
        this.itemCost = itemCost;
    }

    // Checks to see if quantity is less than the reorder threshold
    public boolean isLow() {
        return this.itemQuantity <= this.lowThreshold;
    }

    // Returns the cost formatted in dollars
    public String getFormattedCost() {
        return NumberFormat.getCurrencyInstance(Locale.US).format(itemCost);
    }
}
