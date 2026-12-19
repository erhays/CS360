package edu.snhu.wareforce;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import edu.snhu.wareforce.data.entity.Item;
import edu.snhu.wareforce.viewmodel.ItemViewModel;

public class ItemDetailActivity extends AppCompatActivity {

    public static final String EXTRA_ITEM_ID= "edu.snhu.wareforce.item_id";

    private ItemViewModel mItemViewModel;
    private Item mItem;
    private TextView mNameText, mCategoryText, mQtyText, mCostText, mReorderAmount, mSkuText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_item_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.item_detail_activity), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Read the item id extra
        long itemId = getIntent().getLongExtra(EXTRA_ITEM_ID, -1);
        if (itemId == -1) {
            finish();
            return;
        }

        // Set the UI
        mCategoryText = findViewById(R.id.item_category);
        mNameText = findViewById(R.id.item_name);
        mQtyText = findViewById(R.id.item_qty);
        mCostText = findViewById(R.id.detail_cost_value);
        mReorderAmount = findViewById(R.id.detail_reorder_value);
        mSkuText = findViewById(R.id.detail_sku_value);

        // Get the ViewModel and update the UI
        mItemViewModel = new ViewModelProvider(this).get(ItemViewModel.class);
        mItemViewModel.getItem(itemId).observe(this, item -> {
            if (item == null) {
                finish();
                return;
            }

            mItem = item;
            updateUI(item);
        });

        // Set button listeners
        findViewById(R.id.increment_button).setOnClickListener(v -> changeQuantity(1));
        findViewById(R.id.decrement_button).setOnClickListener(v -> changeQuantity(-1));
        findViewById(R.id.back_button).setOnClickListener(v -> finish());
        findViewById(R.id.edit_button).setOnClickListener(v -> {
            Intent intent = new Intent(this, UpdateItemActivity.class);
            intent.putExtra(UpdateItemActivity.EXTRA_ITEM_ID, mItem.getItemId());
            startActivity(intent);
        });
    }

    private void updateUI(Item item) {
        mNameText.setText(item.getItemName());
        mCategoryText.setText(item.getItemCategory());
        mQtyText.setText(String.valueOf(item.getItemQuantity()));
        mCostText.setText(item.getFormattedCost());
        mReorderAmount.setText(String.valueOf(item.getLowThreshold()));
        mSkuText.setText(item.getItemSku());
    }

    // Helper to handle quantity updates
    private void changeQuantity(int change) {
        mItem.setItemQuantity(mItem.getItemQuantity() + change);
        mItemViewModel.updateItem(mItem);
    }
}