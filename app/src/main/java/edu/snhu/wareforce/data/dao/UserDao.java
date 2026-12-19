package edu.snhu.wareforce.data.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.OnConflictStrategy;
import androidx.room.Update;

import edu.snhu.wareforce.data.entity.User;

@Dao
public interface UserDao {

    // Get a single user
    @Query("SELECT * FROM users WHERE id = :id")
    User getUser(long id);

    // Get user by email
    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    User getUserByEmail(String email);

    // Add a new user
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    long addUser(User user);

    // Update user data
    @Update
    void updateUser(User user);

    // Remove existing user
    @Delete
    void deleteUser(User user);

}
