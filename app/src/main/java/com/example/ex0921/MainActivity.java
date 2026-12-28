package com.example.ex0921;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

/**
 * Main activity demonstrating five different AlertDialog configurations.
 * Includes an options menu to navigate to the Credits screen.
 *
 * @author Noam Sloni
 * @version 1.0
 */
public class MainActivity extends AppCompatActivity {

    private ScrollView mainScrollView;
    private LinearLayout mainLayout;
    private Random random;

    /**
     * Initializes the activity, links UI components, and sets click listeners.
     *
     * @param savedInstanceState Saved instance state bundle.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainScrollView = findViewById(R.id.mainScrollView);
        mainLayout = findViewById(R.id.mainLayout);
        random = new Random();

        Button btn1 = findViewById(R.id.btn1);
        Button btn2 = findViewById(R.id.btn2);
        Button btn3 = findViewById(R.id.btn3);
        Button btn4 = findViewById(R.id.btn4);
        Button btn5 = findViewById(R.id.btn5);

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showMessageOnly();
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showMessageWithIcon();
            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showMessageWithIconAndClose();
            }
        });

        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showTwoButtonsDialog();
            }
        });

        btn5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showThreeButtonsDialog();
            }
        });
    }

    /**
     * Displays an AlertDialog with a message only.
     */
    private void showMessageOnly() {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setTitle("Message");
        adb.setMessage("This is a message-only dialog.");
        AlertDialog ad = adb.create();
        ad.show();
    }

    /**
     * Displays an AlertDialog with a message and an icon.
     */
    private void showMessageWithIcon() {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setTitle("Message with Icon");
        adb.setMessage("This dialog shows a message and an icon.");
        adb.setIcon(android.R.drawable.ic_dialog_info);
        AlertDialog ad = adb.create();
        ad.show();
    }

    /**
     * Displays an AlertDialog with a message, an icon, and a close button.
     */
    private void showMessageWithIconAndClose() {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setTitle("Close Dialog");
        adb.setMessage("Click Close to exit this message.");
        adb.setIcon(android.R.drawable.ic_dialog_alert);
        adb.setPositiveButton("Close", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        AlertDialog ad = adb.create();
        ad.show();
    }

    /**
     * Displays an AlertDialog with two buttons: random color or close.
     */
    private void showTwoButtonsDialog() {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setTitle("Background Color");
        adb.setMessage("Choose an option:");
        adb.setPositiveButton("Random Color", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                changeToRandomColor();
            }
        });
        adb.setNegativeButton("Close", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        AlertDialog ad = adb.create();
        ad.show();
    }

    /**
     * Displays an AlertDialog with three buttons: random color, reset to white, or close.
     */
    private void showThreeButtonsDialog() {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setTitle("Background Color");
        adb.setMessage("Choose one of the options:");
        adb.setPositiveButton("Random Color", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                changeToRandomColor();
            }
        });
        adb.setNeutralButton("Reset to White", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                mainScrollView.setBackgroundColor(Color.WHITE);
                mainLayout.setBackgroundColor(Color.WHITE);
            }
        });
        adb.setNegativeButton("Close", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        AlertDialog ad = adb.create();
        ad.show();
    }

    /**
     * Generates a random RGB color and applies it to the screen background.
     */
    private void changeToRandomColor() {
        int color = Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256));
        mainScrollView.setBackgroundColor(color);
        mainLayout.setBackgroundColor(color);
    }

    /**
     * Inflates the options menu containing the link to the Credits screen.
     *
     * @param menu The options menu.
     * @return true so the menu is displayed.
     */
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    /**
     * Handles selections from the options menu.
     *
     * @param item The selected menu item.
     * @return true if handled, otherwise delegates to superclass.
     */
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menu_credits) {
            Intent intent = new Intent(this, CreditsActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}