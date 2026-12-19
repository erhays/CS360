package edu.snhu.wareforce;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Locale;

import edu.snhu.wareforce.data.entity.Item;
import edu.snhu.wareforce.viewmodel.ItemViewModel;

public class UpdateItemActivity extends AppCompatActivity {
    public static final String EXTRA_ITEM_ID = "edu.snhu.wareforce.update_item_id";
    private Item mItem;
    private TextInputEditText mNameInput, mSkuInput, mQuantityInput, mReorderInput, mCostInput;
    private MaterialAutoCompleteTextView mCategoryInput;
    private Button mSaveButton;
    private ItemViewModel mItemViewModel;
    private TextView mDeleteButton;
    private ImageButton mCancelButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_item);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.update_item_activity), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Instantiate view model
        mItemViewModel = new ViewModelProvider(this).get(ItemViewModel.class);

        // Set UI elements
        mNameInput = findViewById(R.id.item_name);
        mCategoryInput = findViewById(R.id.category_input);
        mSkuInput =  findViewById(R.id.sku);
        mQuantityInput = findViewById(R.id.item_qty);
        mReorderInput = findViewById(R.id.reorder_amount);
        mCostInput = findViewById(R.id.item_cost);
        mSaveButton = findViewById(R.id.save_button);
        mCancelButton = findViewById(R.id.cancel_button);

        // Check if item is new (null) or exists
        long itemId = getIntent().getLongExtra(EXTRA_ITEM_ID, -1);

        // If item extra exists, render the update item UI
        if (itemId != -1) {
            mItem = mItemViewModel.getStaticItem(itemId);

            TextView header = findViewById(R.id.update_item_header);
            header.setText(R.string.edit_item_title);
            mSaveButton.setText(R.string.save_button);

            mDeleteButton = findViewById(R.id.delete_item_link);
            mDeleteButton.setVisibility(View.VISIBLE);
            mDeleteButton.setOnClickListener(v -> {
                mItemViewModel.deleteItem(mItem);

                Toast.makeText(this, "Item Removed", Toast.LENGTH_LONG).show();

                finish();
            });

            mNameInput.setText(mItem.getItemName());
            mCategoryInput.setText(mItem.getItemCategory(), false);
            mSkuInput.setText(mItem.getItemSku());
            mQuantityInput.setText(String.valueOf(mItem.getItemQuantity()));
            mReorderInput.setText(String.valueOf(mItem.getLowThreshold()));
            mCostInput.setText(String.format(Locale.US, "%.2f", mItem.getItemCost()));
        }

        // Set onClick listener for save button
        mSaveButton.setOnClickListener(v -> {

            // Store item values
            String name = mNameInput.getText().toString().trim();
            String category = mCategoryInput.getText().toString().trim();
            String sku = mSkuInput.getText().toString().trim();
            int quantity = Integer.parseInt(mQuantityInput.getText().toString().trim());
            int reorder = Integer.parseInt(mReorderInput.getText().toString().trim());
            float cost = Float.parseFloat(mCostInput.getText().toString().trim());

            // If item is new
            if (mItem == null) {
                Item newItem = new Item(name, category, sku, quantity, reorder, cost);
                mItemViewModel.addItem(newItem);

                Toast.makeText(this, "New Item Added!", Toast.LENGTH_LONG).show();
            }
            // Else, update existing item
            else {
                mItem.setItemName(name);
                mItem.setItemCategory(category);
                mItem.setItemSku(sku);
                mItem.setItemQuantity(quantity);
                mItem.setLowThreshold(reorder);
                mItem.setItemCost(cost);
                mItemViewModel.updateItem(mItem);

                Toast.makeText(this, "Item Updated.", Toast.LENGTH_LONG).show();
            }

            finish();
        });

        // onClick for cancel button
        mCancelButton.setOnClickListener(v -> {
            finish();
        });
    }
}