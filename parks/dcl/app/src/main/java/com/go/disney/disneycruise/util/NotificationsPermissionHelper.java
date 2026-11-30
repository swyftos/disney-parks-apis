package com.go.disney.disneycruise.util;

import android.content.SharedPreferences;
import androidx.core.app.NotificationManagerCompat;
import com.go.disney.disneycruise.vo.NotificationsPermissionStatus;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes5.dex */
public class NotificationsPermissionHelper {
    private final NotificationManagerCompat notificationManagerCompat;
    private final SharedPreferences prefs;

    @Inject
    public NotificationsPermissionHelper(NotificationManagerCompat notificationManagerCompat, @Named("notificationsPermissionHelper") SharedPreferences sharedPreferences) {
        this.notificationManagerCompat = notificationManagerCompat;
        this.prefs = sharedPreferences;
    }

    public boolean isPermissionEnabled() {
        return this.notificationManagerCompat.areNotificationsEnabled();
    }

    public boolean isPermissionRationaleRequired() {
        return this.prefs.getBoolean("permissionRationaleRequired", false);
    }

    public NotificationsPermissionStatus getPermissionStatus() {
        if (!isPermissionEnabled()) {
            if (!isPermissionRationaleRequired()) {
                return NotificationsPermissionStatus.DISABLED;
            }
            return NotificationsPermissionStatus.REJECTED;
        }
        return NotificationsPermissionStatus.ENABLED;
    }
}
