package edu.snhu.wareforce.data;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import edu.snhu.wareforce.data.dao.ItemCategoryDao;
import edu.snhu.wareforce.data.dao.ItemDao;
import edu.snhu.wareforce.data.dao.UserDao;
import edu.snhu.wareforce.data.entity.Item;
import edu.snhu.wareforce.data.entity.ItemCategory;
import edu.snhu.wareforce.data.entity.User;

@Database(entities = {User.class, Item.class, ItemCategory.class}, version = 1)
public abstract class WareforceDatabase extends RoomDatabase {

    public abstract UserDao userDao();
    public abstract ItemDao itemDao();
    public abstract ItemCategoryDao itemCategoryDao();

}
