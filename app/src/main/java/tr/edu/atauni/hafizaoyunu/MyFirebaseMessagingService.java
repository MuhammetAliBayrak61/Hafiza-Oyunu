package tr.edu.atauni.hafizaoyunu;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;

import androidx.core.app.NotificationCompat;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

public class MyFirebaseMessagingService extends FirebaseMessagingService {

    @Override
    public void onMessageReceived(RemoteMessage message) {

        String baslik = message.getNotification().getTitle();
        String mesaj = message.getNotification().getBody();

        NotificationManager manager =
                (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

        String kanalId = "kanal1";

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel kanal = new NotificationChannel(
                    kanalId,
                    "Genel Bildirimler",
                    NotificationManager.IMPORTANCE_HIGH
            );
            manager.createNotificationChannel(kanal);
        }

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(this, kanalId)
                        .setSmallIcon(R.drawable.ic_launcher_foreground)
                        .setContentTitle(baslik)
                        .setContentText(mesaj)
                        .setAutoCancel(true);

        manager.notify(1, builder.build());
    }
}
