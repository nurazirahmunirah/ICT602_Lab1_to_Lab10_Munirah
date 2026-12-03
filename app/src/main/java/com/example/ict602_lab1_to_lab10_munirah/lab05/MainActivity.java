package com.example.ict602_lab1_to_lab10_munirah.lab05;

import android.app.Activity;
import android.os.Bundle;
import android.text.InputType;
import android.util.Patterns;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends Activity {
    private FirebaseAuth auth;
    private LinearLayout content;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        int margin = (int) (24 * getResources().getDisplayMetrics().density);
        content.setPadding(margin, margin, margin, margin);
        scroll.addView(content);
        setContentView(scroll);

        if (FirebaseApp.getApps(this).isEmpty()) {
            text("Firebase setup required", 26);
            text("Add google-services.json for my.edu.ict602labs to the app folder, enable Email/Password in Firebase Authentication, then rebuild.", 17);
            return;
        }

        auth = FirebaseAuth.getInstance();
        if (state == null) {
            text("Lab 5", 32);
            text("Firebase Authentication", 19);
            content.postDelayed(() -> {
                if (!isFinishing() && !isDestroyed()) showAccount();
            }, 700);
        } else {
            showAccount();
        }
    }

    private void showAccount() {
        FirebaseUser user = auth.getCurrentUser();
        if (user == null) {
            showWelcome();
            return;
        }
        content.removeAllViews();
        text("User Profile", 28);
        text(user.getEmail(), 18);
        button("Sign Out").setOnClickListener(view -> {
            auth.signOut();
            showWelcome();
        });
    }

    private void showWelcome() {
        content.removeAllViews();
        text("Firebase Authentication", 26);
        button("Create Account").setOnClickListener(view -> showForm(true));
        button("Sign In").setOnClickListener(view -> showForm(false));
    }

    private void showForm(boolean registering) {
        content.removeAllViews();
        text(registering ? "Create Account" : "Sign In", 26);
        EditText emailField = field("Email address",
                InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        EditText passwordField = field("Password",
                InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        android.widget.CheckBox show = new android.widget.CheckBox(this);
        show.setText("Show password");
        content.addView(show);
        show.setOnCheckedChangeListener((view, checked) -> {
            passwordField.setTransformationMethod(checked ? null
                    : android.text.method.PasswordTransformationMethod.getInstance());
            passwordField.setSelection(passwordField.length());
        });
        Button submit = button(registering ? "Register" : "Sign In");
        Button back = button("Back");
        back.setOnClickListener(view -> showWelcome());
        TextView status = text("", 16);
        status.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        if (!registering) {
            button("Reset Password").setOnClickListener(view -> {
                String email = emailField.getText().toString().trim();
                if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    emailField.setError("Enter your account email");
                    return;
                }
                view.setEnabled(false);
                auth.sendPasswordResetEmail(email).addOnCompleteListener(task -> {
                    if (isFinishing() || isDestroyed()) return;
                    view.setEnabled(true);
                    status.setText(task.isSuccessful() ? "Check your email for reset instructions."
                            : "Could not request a password reset.");
                });
            });
        }

        submit.setOnClickListener(view -> {
            String email = emailField.getText().toString().trim();
            String password = passwordField.getText().toString();
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                emailField.setError("Enter a valid email address");
                return;
            }
            if (password.isEmpty() || (registering && password.length() < 6)) {
                passwordField.setError(registering ? "Use at least six characters" : "Enter your password");
                return;
            }
            submit.setEnabled(false);
            back.setEnabled(false);
            status.setText("Please wait…");
            Task<AuthResult> request = registering
                    ? auth.createUserWithEmailAndPassword(email, password)
                    : auth.signInWithEmailAndPassword(email, password);
            request.addOnCompleteListener(task -> {
                if (isFinishing() || isDestroyed()) return;
                if (task.isSuccessful()) {
                    getSystemService(InputMethodManager.class)
                            .hideSoftInputFromWindow(passwordField.getWindowToken(), 0);
                    showAccount();
                } else {
                    submit.setEnabled(true);
                    back.setEnabled(true);
                    Exception error = task.getException();
                    status.setText(error == null ? "Authentication failed. Try again." : error.getLocalizedMessage());
                }
            });
        });
    }

    private EditText field(String hint, int inputType) {
        EditText edit = new EditText(this);
        edit.setSingleLine(true);
        edit.setHint(hint);
        edit.setInputType(inputType);
        content.addView(edit);
        return edit;
    }

    private TextView text(String value, int size) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        content.addView(view);
        return view;
    }

    private Button button(String label) {
        Button view = new Button(this);
        view.setText(label);
        content.addView(view);
        return view;
    }
}
