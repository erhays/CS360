package edu.snhu.wareforce.viewmodel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import android.util.Base64;

import edu.snhu.wareforce.data.entity.User;
import edu.snhu.wareforce.data.repo.WareforceRepository;

public class UserViewModel extends AndroidViewModel {

    private final WareforceRepository mWareforceRepo;

    public UserViewModel(Application application) {
        super(application);
        mWareforceRepo = WareforceRepository.getInstance(application.getApplicationContext());
    }

    public User getUser(long id) {
        return mWareforceRepo.getUser(id);
    }

    // Auth happens in the view model and returns the user or null
    public User signIn(String email, String password) {
        User user = mWareforceRepo.getUserByEmail(email);

        if (user != null) {
            if (user.getPasswordHash().equals(hash(password))) return user;
        }
        return null;
    }

    // Create a new user
    public long signUp(String email, String password, String firstName, String lastName, String phone) {
        // Redundant check to make sure that invalid sign up is prevented
        if (email == null || email.trim().isEmpty() || password == null || password.length() < 8 ) {
            return -2;
        }
        User user = new User(email, hash(password), firstName, lastName, phone);
        return mWareforceRepo.addUser(user); // Returns -1 if user already exists
    }

    // Private helper to hash string
    private static String hash(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            return Base64.encodeToString(bytes, Base64.NO_WRAP);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

}
