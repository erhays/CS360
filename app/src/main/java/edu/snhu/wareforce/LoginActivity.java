package edu.snhu.wareforce;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.splashscreen.SplashScreen;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import edu.snhu.wareforce.data.entity.User;
import edu.snhu.wareforce.data.repo.WareforceRepository;
import edu.snhu.wareforce.viewmodel.UserViewModel;

public class LoginActivity extends AppCompatActivity {

    private WareforceRepository mWareforceRepo;
    private UserViewModel mUserViewModel;
    private TextInputEditText mEmailInput, mPasswordInput;
    private TextInputLayout mPasswordLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.login), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Instantiate the repo
        mWareforceRepo = WareforceRepository.getInstance(this);

        // and view model
        mUserViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        // Add UI elements
        mEmailInput = findViewById(R.id.email_input);
        mPasswordInput = findViewById(R.id.password_input);
        mPasswordLayout = findViewById(R.id.password_layout);

    }

    // Authenticate user and navigate to inventory
    public void onSignIn(View view) {
        String email = mEmailInput.getText().toString().trim().toLowerCase();
        String password = mPasswordInput.getText().toString().trim();

        // Validate email input
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Enter your email and password.", Toast.LENGTH_SHORT).show();
            return; // Prevents empty login
        }

        // Sign in
        User user = mUserViewModel.signIn(email, password);

        // Null check
        if (user == null) {
            Toast.makeText(this, "Login failed. Please try again.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Show welcome message
        String name = user.getUserFirstName();
        String welcomeMessage = name.isEmpty() ? "Welcome back!" : "Welcome back, " + name + "!";

        Toast.makeText(this, welcomeMessage, Toast.LENGTH_SHORT).show();

        // Start inventory list
        Intent intent = new Intent(this, InventoryListActivity.class);
        startActivity(intent);
    }

    // Navigate to signup activity
    public void onSignUp(View view) {
        Intent intent = new Intent(this, SignUpActivity.class);
        startActivity(intent);
    }
}