package edu.snhu.wareforce.data.repo;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.room.Room;

import java.util.List;

import edu.snhu.wareforce.data.WareforceDatabase;
import edu.snhu.wareforce.data.dao.ItemCategoryDao;
import edu.snhu.wareforce.data.dao.ItemDao;
import edu.snhu.wareforce.data.dao.UserDao;
import edu.snhu.wareforce.data.entity.Item;
import edu.snhu.wareforce.data.entity.ItemCategory;
import edu.snhu.wareforce.data.entity.User;

public class WareforceRepository {

    private static WareforceRepository mWareforceRepo;
    private final UserDao mUserDao;
    private final ItemDao mItemDao;
    private final ItemCategoryDao mItemCategoryDao;

    // The one and only
    public static WareforceRepository getInstance(Context context) {
        if (mWareforceRepo == null) {
            mWareforceRepo = new WareforceRepository(context);
        }
        return mWareforceRepo;
    }

    // Private constructor prevents external instantiation
    private WareforceRepository(Context context) {
        WareforceDatabase database = Room.databaseBuilder(context.getApplicationContext(), WareforceDatabase.class, "wareforce.db")
                .allowMainThreadQueries()
                .build();

        mUserDao = database.userDao();
        mItemDao = database.itemDao();
        mItemCategoryDao = database.itemCategoryDao();
    }

    /***********************************************
     *           User database methods
     ***********************************************/

    public long addUser(User user) {
        return mUserDao.addUser(user); // Returns -1 if user already exists
    }

    public User getUser(long userId) {
        return mUserDao.getUser(userId);
    }

    public User getUserByEmail(String email) {
        return mUserDao.getUserByEmail(email);
    }

    public void updateUser(User user) {
        mUserDao.updateUser(user);
    }

    public void deleteUser(User user) {
        mUserDao.deleteUser(user);
    }

    /***********************************************
     *            Item database methods
     ***********************************************/

    public void addItem(Item item) {
        long itemId = mItemDao.addItem(item);
    }

    public LiveData<Item> getItem(long itemId) {
        return mItemDao.getItem(itemId);
    }

    public Item getStaticItem(long id) {
        return mItemDao.getStaticItem(id);
    }

    public List<Item> getItemsList() {
        return mItemDao.getItemsList();
    }

    public List<Item> getLowItems() {
        return mItemDao.getLowItems();
    }

    public LiveData<List<Item>> getAllItems() {
        return mItemDao.getAllItems();
    }

    public void updateItem(Item item) {
        mItemDao.updateItem(item);
    }

    public void deleteItem(Item item) {
        mItemDao.deleteItem(item);
    }
}