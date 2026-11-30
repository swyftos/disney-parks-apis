package xe;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class b {
    private final Context a;
    private final Integer b;
    private final String c;
    private NotificationCompat.Builder d;

    public b(Context context, String str, Integer num, d dVar) {
        this.a = context;
        this.b = num;
        this.c = str;
        this.d = new NotificationCompat.Builder(context, str).setPriority(1);
        e(dVar, false);
    }

    @SuppressLint({"UnspecifiedImmutableFlag"})
    private PendingIntent b() {
        Intent launchIntentForPackage = this.a.getPackageManager().getLaunchIntentForPackage(this.a.getPackageName());
        if (launchIntentForPackage == null) {
            return null;
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.setFlags(270532608);
        return PendingIntent.getActivity(this.a, 0, launchIntentForPackage, 201326592);
    }

    private int c(String str, String str2) {
        return this.a.getResources().getIdentifier(str, str2, this.a.getPackageName());
    }

    private void e(d dVar, boolean z) {
        int iC = c(dVar.c().b(), dVar.c().a());
        if (iC == 0) {
            c("ic_launcher.png", "mipmap");
        }
        this.d = this.d.setContentTitle(dVar.e()).setSmallIcon(iC).setContentText(dVar.d()).setContentIntent(b()).setOngoing(dVar.h());
        Integer numA = dVar.a();
        if (numA != null) {
            this.d = this.d.setColor(numA.intValue());
        }
        if (z) {
            NotificationManagerCompat.from(this.a).notify(this.b.intValue(), this.d.build());
        }
    }

    public Notification a() {
        return this.d.build();
    }

    public void d(String str) {
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(this.a);
        NotificationChannel notificationChannel = new NotificationChannel(this.c, str, 0);
        notificationChannel.setLockscreenVisibility(0);
        notificationManagerCompatFrom.createNotificationChannel(notificationChannel);
    }

    public void f(d dVar, boolean z) {
        e(dVar, z);
    }
}
