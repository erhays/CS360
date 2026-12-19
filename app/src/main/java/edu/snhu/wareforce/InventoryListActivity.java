package edu.snhu.wareforce;

import android.Manifest;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import edu.snhu.wareforce.data.entity.Item;
import edu.snhu.wareforce.viewmodel.ItemViewModel;

public class InventoryListActivity extends AppCompatActivity {

    private final List<Item> mItems = new ArrayList<>();
    private ItemAdapter mAdapter;
    private TextView mInventoryCount;
    private ItemViewModel mItemViewModel;
    private final ActivityResultLauncher<String> mPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), granted -> {});

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inventory_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.inventory_list_activity), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Add onClick listener for FAB
        findViewById(R.id.add_item).setOnClickListener(v -> {
            startActivity(new Intent(this, UpdateItemActivity.class));
        });

        mItemViewModel = new ViewModelProvider(this).get(ItemViewModel.class);

        mInventoryCount = findViewById(R.id.inventory_header);

        RecyclerView recyclerView = findViewById(R.id.inventory_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        DividerItemDecoration divider = new DividerItemDecoration(recyclerView.getContext(),
                DividerItemDecoration.VERTICAL);
        recyclerView.addItemDecoration(divider);

        mAdapter = new ItemAdapter(mItems);
        recyclerView.setAdapter(mAdapter);

        // Update UI on changes to items list
        mItemViewModel.getAllItems().observe(this, items -> {
            updateUI(items);
        });

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            mPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
        }
    }

    private class ItemHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private Item mItem;
        private final TextView mItemName;
        private final TextView mItemQty;
        private final ImageButton mItemDecrement;
        private final ImageButton mItemIncrement;

        public ItemHolder(LayoutInflater inflater, ViewGroup parent) {
            super(inflater.inflate(R.layout.inventory_list_item, parent, false));
            itemView.setOnClickListener(this);
            mItemName = itemView.findViewById(R.id.item_name);
            mItemQty = itemView.findViewById(R.id.item_qty);
            mItemDecrement = itemView.findViewById(R.id.decrement_button);
            mItemIncrement = itemView.findViewById(R.id.increment_button);

            // Increment button listener
            mItemIncrement.setOnClickListener(v -> {
                mItem.setItemQuantity(mItem.getItemQuantity() + 1);
                mItemViewModel.updateItem(mItem);
            });

            // Decrement button listener
            mItemDecrement.setOnClickListener(v -> {
                mItem.setItemQuantity(mItem.getItemQuantity() - 1);
                mItemViewModel.updateItem(mItem);
            });
        }

        public void bind(Item item, int position) {
            mItem = item;
            mItemName.setText(item.getItemName());
            mItemQty.setText(String.valueOf(item.getItemQuantity()));
        }

        @Override
        public void onClick(View view) {
            Intent intent = new Intent(InventoryListActivity.this, ItemDetailActivity.class);
            intent.putExtra(ItemDetailActivity.EXTRA_ITEM_ID, mItem.getItemId());

            startActivity(intent);
        }
    }

    private class ItemAdapter extends RecyclerView.Adapter<ItemHolder> {

        private final List<Item> mItemList;

        public ItemAdapter(List<Item> items) {
            mItemList = items;
        }

        @NonNull
        @Override
        public ItemHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
            return new ItemHolder(layoutInflater, parent);
        }

        @Override
        public void onBindViewHolder(ItemHolder holder, int position) {
            holder.bind(mItemList.get(position), position);
        }

        @Override
        public int getItemCount() {
            return mItemList.size();
        }
    }

    private void updateUI(List<Item> items) {
        mItems.clear();
        mItems.addAll(items);
        mAdapter.notifyDataSetChanged();

        mInventoryCount.setText(String.valueOf(items.size()));
    }
}