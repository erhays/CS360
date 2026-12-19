package edu.snhu.wareforce.viewmodel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;

import java.util.List;

import edu.snhu.wareforce.ReorderWorker;
import edu.snhu.wareforce.data.entity.Item;
import edu.snhu.wareforce.data.repo.WareforceRepository;

public class ItemViewModel extends AndroidViewModel {

    private final WareforceRepository mWareforceRepo;

    public ItemViewModel(Application application) {
        super(application);
        mWareforceRepo = WareforceRepository.getInstance(application.getApplicationContext());
    }

    public LiveData<Item> getItem(long id) {
        return mWareforceRepo.getItem(id);
    }

    public Item getStaticItem(long id) {
        return mWareforceRepo.getStaticItem(id);
    }

    public LiveData<List<Item>> getAllItems() {
        return mWareforceRepo.getAllItems();
    }

    public void addItem(Item item) {
        mWareforceRepo.addItem(item);

        // Check new items immediately for low stock
        WorkManager.getInstance(getApplication())
                .enqueue(OneTimeWorkRequest.from(ReorderWorker.class));
    }

    public void updateItem(Item item) {
        mWareforceRepo.updateItem(item);

        // Runs in background to check low items
        WorkManager.getInstance(getApplication())
                .enqueue(OneTimeWorkRequest.from(ReorderWorker.class));
    }

    public void deleteItem(Item item) {
        mWareforceRepo.deleteItem(item);
    }
}
