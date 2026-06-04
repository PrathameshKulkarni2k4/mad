package com.example.menudemo;
 
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
 
public class MainActivity extends AppCompatActivity {
 
    TextView tvContextItem, tvResult;
    Button btnPopup;
 
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
 
        tvContextItem = findViewById(R.id.tvContextItem);
        tvResult      = findViewById(R.id.tvResult);
        btnPopup      = findViewById(R.id.btnPopup);
 
        // ── Context Menu Registration ─────────────────────
        // This tells Android: when the user long-presses tvContextItem,
        // call onCreateContextMenu() below
        registerForContextMenu(tvContextItem);
 
        // ── Popup Menu ────────────────────────────────────
        btnPopup.setOnClickListener(v -> {
            // Create popup anchored to the button
            PopupMenu popupMenu = new PopupMenu(MainActivity.this, btnPopup);
            // Inflate our popup_menu.xml into this popup
            popupMenu.getMenuInflater().inflate(R.menu.popup_menu, popupMenu.getMenu());
            // Handle item clicks
            popupMenu.setOnMenuItemClickListener(item -> {
                tvResult.setText("Popup selected: " + item.getTitle());
                return true;
            });
            popupMenu.show();
        });
    }
 
    // ════════════════════════════════════════════════════════
    // OPTIONS MENU — appears in ActionBar (3-dot icon)
    // ════════════════════════════════════════════════════════
 
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate our options_menu.xml into the ActionBar menu
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true; // must return true to show the menu
    }
 
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menuSettings) {
            tvResult.setText("Options: Settings selected");
        } else if (id == R.id.menuHelp) {
            tvResult.setText("Options: Help selected");
        } else if (id == R.id.menuAbout) {
            tvResult.setText("Options: About selected");
        }
        return true;
    }
 
    // ════════════════════════════════════════════════════════
    // CONTEXT MENU — appears on long-press of tvContextItem
    // ════════════════════════════════════════════════════════
 
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Choose an action");
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }
 
    @Override
    public boolean onContextItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.ctxCopy) {
            tvResult.setText("Context: Copy selected");
        } else if (id == R.id.ctxDelete) {
            tvResult.setText("Context: Delete selected");
        } else if (id == R.id.ctxShare) {
            tvResult.setText("Context: Share selected");
        }
        return true;
    }
}
