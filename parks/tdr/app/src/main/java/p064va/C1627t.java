package p064va;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.NotificationSettingsStore;
import jp.tokyodisneyresort.portalapp.ui.user.NotificationSettingsActivity;
import p066w8.d;
import p070x8.W2;

/* JADX INFO: renamed from: va.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NotificationSettingsActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C1627t {
    public static void a(NotificationSettingsActivity notificationSettingsActivity, W2 w2) {
        notificationSettingsActivity.actionCreator = w2;
    }

    public static void b(NotificationSettingsActivity notificationSettingsActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        notificationSettingsActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void c(NotificationSettingsActivity notificationSettingsActivity, d dVar) {
        notificationSettingsActivity.dispatcher = dVar;
    }

    public static void d(NotificationSettingsActivity notificationSettingsActivity, NotificationSettingsStore notificationSettingsStore) {
        notificationSettingsActivity.sharedStore = notificationSettingsStore;
    }
}
