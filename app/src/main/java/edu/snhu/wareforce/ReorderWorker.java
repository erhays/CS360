package edu.snhu.wareforce;

import static android.content.Context.NOTIFICATION_SERVICE;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import java.util.List;

import edu.snhu.wareforce.data.entity.Item;
import edu.snhu.wareforce.data.repo.WareforceRepository;

/*************************************************************
 * The ReorderWorker() class builds a background worker
 * that continually checks the low inventory status
 * of the items in the inventory and sends a notification
 * when an item goes below the reorder threshold
 ***************************************************************/

public class ReorderWorker extends Worker {

    private static final String CHANNEL_ID = "reorder_channel";
    private final NotificationManager mNotificationManager;

    public ReorderWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
        mNotificationManager = (NotificationManager) context.getSystemService(NOTIFICATION_SERVICE);
    }

    @NonNull
    @Override
    public Result doWork() {
        createReorderNotificationChannel();

        // Build the notification for each low item in the list
        List<Item> lowItems = WareforceRepository.getInstance(getApplicationContext()).getLowItems();
        for (Item item : lowItems) {
            Notification notification = new NotificationCompat.Builder(getApplicationContext(), CHANNEL_ID)
                    .setSmallIcon(R.drawable.wareforce_logo)
                    .setColor(ContextCompat.getColor(getApplicationContext(), R.color.primary_blue))
                    .setContentTitle(getApplicationContext().getString(R.string.low_stock_title, item.getItemName()))
                    .setContentText(getApplicationContext().getString(R.string.low_stock_text,
                            item.getItemQuantity()))
                    .setOnlyAlertOnce(true)
                    .build();

            mNotificationManager.notify((int) item.getItemId(), notification);
        }
        return Result.success();
    }

    // Create the notification channel
    private void createReorderNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = getApplicationContext().getString(R.string.reorder_channel);
            String description = getApplicationContext().getString(R.string.channel_description);
            int importance = NotificationManager.IMPORTANCE_HIGH; // To show heads-up notification
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);
            mNotificationManager.createNotificationChannel(channel);
        }

    }
}
