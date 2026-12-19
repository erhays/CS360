package edu.snhu.wareforce.data.entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "users", indices = {@Index(value = "email", unique = true)})
public class User {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private long userId;

    @NonNull
    @ColumnInfo(name = "email")
    private String userEmail;

    @NonNull
    @ColumnInfo(name = "password_hash")
    private String passwordHash;

    @ColumnInfo(name = "first_name")
    private String userFirstName;

    @ColumnInfo(name = "last_name")
    private String userLastName;

    @ColumnInfo(name = "phone_number")
    private String userPhone;

    public User() {
        userEmail = "";
        passwordHash = "";
    }

    // Parameterized constructor
    @Ignore
    public User(@NonNull String email, @NonNull String password, String firstName, String lastName, String phone) {
        this.userEmail = email;
        this.passwordHash = password;
        this.userFirstName = firstName;
        this.userLastName = lastName;
        this.userPhone = phone;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    @NonNull
    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(@NonNull String userEmail) {
        this.userEmail = userEmail;
    }

    @NonNull
    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(@NonNull String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getUserFirstName() {
        return userFirstName;
    }

    public void setUserFirstName(String userFirstName) {
        this.userFirstName = userFirstName;
    }

    public String getUserLastName() {
        return userLastName;
    }

    public void setUserLastName(String userLastName) {
        this.userLastName = userLastName;
    }

    public String getUserPhone() {
        return userPhone;
    }

    public void setUserPhone(String userPhone) {
        this.userPhone = userPhone;
    }
}
