package androidx.browser.trusted;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.support.customtabs.trusted.ITrustedWebActivityService;
import androidx.core.app.NotificationManagerCompat;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public abstract class TrustedWebActivityService extends Service {
    public static final String ACTION_TRUSTED_WEB_ACTIVITY_SERVICE = "android.support.customtabs.trusted.TRUSTED_WEB_ACTIVITY_SERVICE";
    public static final String KEY_SMALL_ICON_BITMAP = "android.support.customtabs.trusted.SMALL_ICON_BITMAP";
    public static final String KEY_SUCCESS = "androidx.browser.trusted.SUCCESS";
    public static final String META_DATA_NAME_SMALL_ICON = "android.support.customtabs.trusted.SMALL_ICON";
    public static final int SMALL_ICON_NOT_SET = -1;
    private final ITrustedWebActivityService.Stub mBinder;
    private NotificationManager mNotificationManager;
    int mVerifiedUid;

    public abstract TokenStore getTokenStore();

    public Bundle onExtraCommand(String r1, Bundle r2, TrustedWebActivityCallbackRemote r3) {
        return null;
    }

    public TrustedWebActivityService() {
        this.mVerifiedUid = -1;
        this.mBinder = new AnonymousClass1(this);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.mNotificationManager = (NotificationManager) getSystemService("notification");
    }

    public boolean onAreNotificationsEnabled(String r2) {
        ensureOnCreateCalled();
        if (NotificationManagerCompat.from(this).areNotificationsEnabled() == true) goto L7;
        return false;
    L7:
        return NotificationApiHelperForO.isChannelEnabled(this.mNotificationManager, channelNameToId(r2));
    }

    public boolean onNotifyNotificationWithChannel(String r4, int r5, Notification r6, String r7) {
        ensureOnCreateCalled();
        if (NotificationManagerCompat.from(this).areNotificationsEnabled() == true) goto L5;
        return false;
    L5:
        String r0 = channelNameToId(r7);
        Notification r8 = NotificationApiHelperForO.copyNotificationOntoChannel(this, this.mNotificationManager, r6, r0, r7);
        if (NotificationApiHelperForO.isChannelEnabled(this.mNotificationManager, r0) == true) goto L8;
        return false;
    L8:
        this.mNotificationManager.notify(r4, r5, r8);
        return true;
    }

    public void onCancelNotification(String r1, int r2) {
        ensureOnCreateCalled();
        this.mNotificationManager.cancel(r1, r2);
    }

    public Parcelable[] onGetActiveNotifications() {
        ensureOnCreateCalled();
        return NotificationApiHelperForM.getActiveNotifications(this.mNotificationManager);
    }

    public Bundle onGetSmallIconBitmap() {
        int r0 = onGetSmallIconId();
        Bundle r1 = new Bundle();
        if (r0 != (-1)) goto L5;
        return r1;
    L5:
        r1.putParcelable(KEY_SMALL_ICON_BITMAP, BitmapFactory.decodeResource(getResources(), r0));
        return r1;
    }

    public int onGetSmallIconId() {
        ServiceInfo r4 = getPackageManager().getServiceInfo(new ComponentName(this, getClass()), 128);     // Catch: PackageManager.NameNotFoundException -> L8
        if (r4.metaData != null) goto L6;
        return -1;
    L6:
        return r4.metaData.getInt(META_DATA_NAME_SMALL_ICON, -1);
    L8:
        return -1;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent r1) {
        return this.mBinder;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent r2) {
        this.mVerifiedUid = -1;
        return super.onUnbind(r2);
    }

    private static String channelNameToId(String r3) {
        return r3.toLowerCase(Locale.ROOT).replace(' ', '_') + "_channel_id";
    }

    private void ensureOnCreateCalled() {
        if (this.mNotificationManager == null) goto L6;
        return;
    L6:
        throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
    }
}
