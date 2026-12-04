package p061ua;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.UseDateSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.usedateselect.UseDateSelectActivity;
import p066w8.d;
import p070x8.P3;

/* JADX INFO: compiled from: UseDateSelectActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class A {
    public static void a(UseDateSelectActivity useDateSelectActivity, P3 p3) {
        useDateSelectActivity.actionCreator = p3;
    }

    public static void b(UseDateSelectActivity useDateSelectActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        useDateSelectActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void c(UseDateSelectActivity useDateSelectActivity, d dVar) {
        useDateSelectActivity.dispatcher = dVar;
    }

    public static void d(UseDateSelectActivity useDateSelectActivity, UseDateSelectScreenStore useDateSelectScreenStore) {
        useDateSelectActivity.sharedStore = useDateSelectScreenStore;
    }
}
