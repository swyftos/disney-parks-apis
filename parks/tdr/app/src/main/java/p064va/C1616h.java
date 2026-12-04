package p064va;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.JoinGroupIdStore;
import jp.tokyodisneyresort.portalapp.ui.user.JoinGroupIdActivity;
import p066w8.d;
import p070x8.I0;

/* JADX INFO: renamed from: va.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JoinGroupIdActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C1616h {
    public static void a(JoinGroupIdActivity joinGroupIdActivity, I0 i0) {
        joinGroupIdActivity.actionCreator = i0;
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
