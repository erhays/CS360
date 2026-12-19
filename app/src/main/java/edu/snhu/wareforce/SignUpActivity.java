package edu.snhu.wareforce;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import edu.snhu.wareforce.data.entity.User;
import edu.snhu.wareforce.viewmodel.UserViewModel;

public class SignUpActivity extends AppCompatActivity {

    private TextInputEditText mFirstName, mLastName, mEmail, mPhone, mPassword;
    private TextInputLayout mEmailLayout, mPasswordLayout;
    private UserViewModel mUserViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.signup), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mFirstName  =  findViewById(R.id.first_name_input);
        mLastName = findViewById(R.id.last_name_input);
        mEmail = findViewById(R.id.email_input);
        mPhone = findViewById(R.id.phone_input);
        mPassword = findViewById(R.id.password_input);

        mEmailLayout = findViewById(R.id.email_layout);
        mPasswordLayout = findViewById(R.id.password_layout);

        mUserViewModel = new ViewModelProvider(this).get(UserViewModel.class);
    }

    public void onSignUp(View view) {
        String firstName = mFirstName.getText().toString().trim();
        String lastName = mLastName.getText().toString().trim();
        String email = mEmail.getText().toString().trim().toLowerCase();
        String phone = mPhone.getText().toString().trim();
        String password = mPassword.getText().toString().trim();

        // Clear old errors
        mEmailLayout.setError(null);
        mPasswordLayout.setError(null);

        // Basic validation
        if (email.isEmpty()) {
            mEmailLayout.setError("Email is required.");
            return; // Exits onSignUp on error
        }

        if (password.length() < 8) {
            mPasswordLayout.setError("Password must be at least 8 characters.");
            return;
        }


        long newUserId = mUserViewModel.signUp(email, password, firstName, lastName, phone);

        // Duplicate sign up
        if (newUserId == -1) {
            Toast.makeText(this, "User with that email address already exists.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Invalid sign up
        if (newUserId == -2) {
            Toast.makeText(this, "Invalid email or password.", Toast.LENGTH_LONG).show();
            return;
        }

        Toast.makeText(this, "Welcome to Wareforce!", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, InventoryListActivity.class);
        startActivity(intent);

    }

    // Switch to log in screen
    public void onSignIn(View view) {
        Intent intent = new Intent(this, LoginActivity.class);
        startActivity(intent);
    }
}