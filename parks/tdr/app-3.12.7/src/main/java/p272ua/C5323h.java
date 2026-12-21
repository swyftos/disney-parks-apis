package p272ua;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.JoinGroupIdStore;
import jp.tokyodisneyresort.portalapp.ui.user.JoinGroupIdActivity;
import p283v8.d;
import p296w8.M0;

/* JADX INFO: renamed from: ua.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JoinGroupIdActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C5323h {
    public static void a(JoinGroupIdActivity joinGroupIdActivity, M0 m10) {
        joinGroupIdActivity.actionCreator = m10;
    }

    public static void b(JoinGroupIdActivity joinGroupIdActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        joinGroupIdActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void c(JoinGroupIdActivity joinGroupIdActivity, d dVar) {
        joinGroupIdActivity.dispatcher = dVar;
    }

    public static void d(JoinGroupIdActivity joinGroupIdActivity, JoinGroupIdStore joinGroupIdStore) {
        joinGroupIdActivity.sharedStore = joinGroupIdStore;
    }
}
