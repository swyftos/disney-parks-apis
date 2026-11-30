package androidx.browser.trusted;

import android.app.Notification;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.customtabs.trusted.ITrustedWebActivityCallback;
import android.support.customtabs.trusted.ITrustedWebActivityService;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class TrustedWebActivityServiceConnection {
    private static final String KEY_ACTIVE_NOTIFICATIONS = "android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS";
    private static final String KEY_CHANNEL_NAME = "android.support.customtabs.trusted.CHANNEL_NAME";
    private static final String KEY_NOTIFICATION = "android.support.customtabs.trusted.NOTIFICATION";
    private static final String KEY_NOTIFICATION_SUCCESS = "android.support.customtabs.trusted.NOTIFICATION_SUCCESS";
    private static final String KEY_PLATFORM_ID = "android.support.customtabs.trusted.PLATFORM_ID";
    private static final String KEY_PLATFORM_TAG = "android.support.customtabs.trusted.PLATFORM_TAG";
    private final ComponentName mComponentName;
    private final ITrustedWebActivityService mService;

    static class ActiveNotificationsArgs {
        public final Parcelable[] notifications;

        ActiveNotificationsArgs(Parcelable[] r1) {
            this.notifications = r1;
        }

        public static ActiveNotificationsArgs fromBundle(Bundle r2) {
            TrustedWebActivityServiceConnection.ensureBundleContains(r2, TrustedWebActivityServiceConnection.KEY_ACTIVE_NOTIFICATIONS);
            return new ActiveNotificationsArgs(r2.getParcelableArray(TrustedWebActivityServiceConnection.KEY_ACTIVE_NOTIFICATIONS));
        }

        public Bundle toBundle() {
            Bundle r0 = new Bundle();
            r0.putParcelableArray(TrustedWebActivityServiceConnection.KEY_ACTIVE_NOTIFICATIONS, this.notifications);
            return r0;
        }
    }

    static class CancelNotificationArgs {
        public final int platformId;
        public final String platformTag;

        CancelNotificationArgs(String r1, int r2) {
            this.platformTag = r1;
            this.platformId = r2;
        }

        public static CancelNotificationArgs fromBundle(Bundle r3) {
            TrustedWebActivityServiceConnection.ensureBundleContains(r3, TrustedWebActivityServiceConnection.KEY_PLATFORM_TAG);
            TrustedWebActivityServiceConnection.ensureBundleContains(r3, TrustedWebActivityServiceConnection.KEY_PLATFORM_ID);
            return new CancelNotificationArgs(r3.getString(TrustedWebActivityServiceConnection.KEY_PLATFORM_TAG), r3.getInt(TrustedWebActivityServiceConnection.KEY_PLATFORM_ID));
        }

        public Bundle toBundle() {
            Bundle r0 = new Bundle();
            r0.putString(TrustedWebActivityServiceConnection.KEY_PLATFORM_TAG, this.platformTag);
            r0.putInt(TrustedWebActivityServiceConnection.KEY_PLATFORM_ID, this.platformId);
            return r0;
        }
    }

    static class NotificationsEnabledArgs {
        public final String channelName;

        NotificationsEnabledArgs(String r1) {
            this.channelName = r1;
        }

        public static NotificationsEnabledArgs fromBundle(Bundle r2) {
            TrustedWebActivityServiceConnection.ensureBundleContains(r2, TrustedWebActivityServiceConnection.KEY_CHANNEL_NAME);
            return new NotificationsEnabledArgs(r2.getString(TrustedWebActivityServiceConnection.KEY_CHANNEL_NAME));
        }

        public Bundle toBundle() {
            Bundle r0 = new Bundle();
            r0.putString(TrustedWebActivityServiceConnection.KEY_CHANNEL_NAME, this.channelName);
            return r0;
        }
    }

    static class NotifyNotificationArgs {
        public final String channelName;
        public final Notification notification;
        public final int platformId;
        public final String platformTag;

        NotifyNotificationArgs(String r1, int r2, Notification r3, String r4) {
            this.platformTag = r1;
            this.platformId = r2;
            this.notification = r3;
            this.channelName = r4;
        }

        public static NotifyNotificationArgs fromBundle(Bundle r5) {
            TrustedWebActivityServiceConnection.ensureBundleContains(r5, TrustedWebActivityServiceConnection.KEY_PLATFORM_TAG);
            TrustedWebActivityServiceConnection.ensureBundleContains(r5, TrustedWebActivityServiceConnection.KEY_PLATFORM_ID);
            TrustedWebActivityServiceConnection.ensureBundleContains(r5, TrustedWebActivityServiceConnection.KEY_NOTIFICATION);
            TrustedWebActivityServiceConnection.ensureBundleContains(r5, TrustedWebActivityServiceConnection.KEY_CHANNEL_NAME);
            return new NotifyNotificationArgs(r5.getString(TrustedWebActivityServiceConnection.KEY_PLATFORM_TAG), r5.getInt(TrustedWebActivityServiceConnection.KEY_PLATFORM_ID), (Notification) r5.getParcelable(TrustedWebActivityServiceConnection.KEY_NOTIFICATION), r5.getString(TrustedWebActivityServiceConnection.KEY_CHANNEL_NAME));
        }

        public Bundle toBundle() {
            Bundle r0 = new Bundle();
            r0.putString(TrustedWebActivityServiceConnection.KEY_PLATFORM_TAG, this.platformTag);
            r0.putInt(TrustedWebActivityServiceConnection.KEY_PLATFORM_ID, this.platformId);
            r0.putParcelable(TrustedWebActivityServiceConnection.KEY_NOTIFICATION, this.notification);
            r0.putString(TrustedWebActivityServiceConnection.KEY_CHANNEL_NAME, this.channelName);
            return r0;
        }
    }

    static class ResultArgs {
        public final boolean success;

        ResultArgs(boolean r1) {
            this.success = r1;
        }

        public static ResultArgs fromBundle(Bundle r2) {
            TrustedWebActivityServiceConnection.ensureBundleContains(r2, TrustedWebActivityServiceConnection.KEY_NOTIFICATION_SUCCESS);
            return new ResultArgs(r2.getBoolean(TrustedWebActivityServiceConnection.KEY_NOTIFICATION_SUCCESS));
        }

        public Bundle toBundle() {
            Bundle r0 = new Bundle();
            r0.putBoolean(TrustedWebActivityServiceConnection.KEY_NOTIFICATION_SUCCESS, this.success);
            return r0;
        }
    }

    TrustedWebActivityServiceConnection(ITrustedWebActivityService r1, ComponentName r2) {
        this.mService = r1;
        this.mComponentName = r2;
    }

    public boolean areNotificationsEnabled(String r2) throws RemoteException {
        Bundle r3 = new NotificationsEnabledArgs(r2).toBundle();
        return ResultArgs.fromBundle(this.mService.areNotificationsEnabled(r3)).success;
    }

    public boolean notify(String r2, int r3, Notification r4, String r5) throws RemoteException {
        Bundle r6 = new NotifyNotificationArgs(r2, r3, r4, r5).toBundle();
        return ResultArgs.fromBundle(this.mService.notifyNotificationWithChannel(r6)).success;
    }

    public void cancel(String r2, int r3) throws RemoteException {
        Bundle r4 = new CancelNotificationArgs(r2, r3).toBundle();
        this.mService.cancelNotification(r4);
    }

    public Parcelable[] getActiveNotifications() throws RemoteException {
        return ActiveNotificationsArgs.fromBundle(this.mService.getActiveNotifications()).notifications;
    }

    public int getSmallIconId() throws RemoteException {
        return this.mService.getSmallIconId();
    }

    public Bitmap getSmallIconBitmap() throws RemoteException {
        return (Bitmap) this.mService.getSmallIconBitmap().getParcelable(TrustedWebActivityService.KEY_SMALL_ICON_BITMAP);
    }

    public ComponentName getComponentName() {
        return this.mComponentName;
    }

    public Bundle sendExtraCommand(String r1, Bundle r2, TrustedWebActivityCallback r3) throws RemoteException {
        ITrustedWebActivityCallback r4 = wrapCallback(r3);
        if (r4 != null) goto L5;
        IBinder r5 = null;
    L7:
        return this.mService.extraCommand(r1, r2, r5);
    L5:
        r5 = r4.asBinder();
        goto L7
    }

    static void ensureBundleContains(Bundle r2, String r3) {
        if (r2.containsKey(r3) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Bundle must contain " + r3);
    }

    private static ITrustedWebActivityCallback wrapCallback(final TrustedWebActivityCallback r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return new AnonymousClass1(r1);
    }
}
