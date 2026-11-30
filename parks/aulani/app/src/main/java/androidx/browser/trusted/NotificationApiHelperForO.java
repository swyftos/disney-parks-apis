package androidx.browser.trusted;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class NotificationApiHelperForO {
    static boolean isChannelEnabled(NotificationManager r0, String r1) {
        NotificationChannel r2 = r0.getNotificationChannel(r1);
        if (r2 != null) goto L5;
        return true;
    L5:
        if (r2.getImportance() != 0) goto L11;
        return false;
    L11:
        return true;
    }

    static Notification copyNotificationOntoChannel(Context r2, NotificationManager r3, Notification r4, String r5, String r6) {
        r3.createNotificationChannel(new NotificationChannel(r5, r6, 3));
        if (r3.getNotificationChannel(r5).getImportance() != 0) goto L6;
        return null;
    L6:
        Notification.Builder r7 = Notification.Builder.recoverBuilder(r2, r4);
        r7.setChannelId(r5);
        return r7.build();
    }

    private NotificationApiHelperForO() {
    }
}
