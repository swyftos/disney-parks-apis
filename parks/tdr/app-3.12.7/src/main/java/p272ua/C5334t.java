package p272ua;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.NotificationSettingsStore;
import jp.tokyodisneyresort.portalapp.ui.user.NotificationSettingsActivity;
import p283v8.d;
import p296w8.C5612w3;

/* JADX INFO: renamed from: ua.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NotificationSettingsActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C5334t {
    public static void a(NotificationSettingsActivity notificationSettingsActivity, C5612w3 c5612w3) {
        notificationSettingsActivity.actionCreator = c5612w3;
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
