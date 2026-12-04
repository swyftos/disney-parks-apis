package p027ja;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassActivity;
import p066w8.d;
import p070x8.C1823q3;

/* JADX INFO: renamed from: ja.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PriorityPassActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0788j {
    public static void a(PriorityPassActivity priorityPassActivity, C1823q3 c1823q3) {
        priorityPassActivity.actionCreator = c1823q3;
    }

    public static void b(PriorityPassActivity priorityPassActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        priorityPassActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void c(PriorityPassActivity priorityPassActivity, d dVar) {
        priorityPassActivity.dispatcher = dVar;
    }

    public static void d(PriorityPassActivity priorityPassActivity, PriorityPassScreenStore priorityPassScreenStore) {
        priorityPassActivity.sharedStore = priorityPassScreenStore;
    }
}
