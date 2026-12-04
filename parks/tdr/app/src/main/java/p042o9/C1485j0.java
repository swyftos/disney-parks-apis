package p042o9;

import D8.LocationState;
import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.MainScreenStore;
import jp.tokyodisneyresort.portalapp.ui.main.MainActivity;
import p066w8.d;
import p066w8.q;
import p070x8.C1830s1;
import p070x8.G1;

/* JADX INFO: renamed from: o9.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MainActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C1485j0 {
    public static void a(MainActivity mainActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        mainActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void b(MainActivity mainActivity, d dVar) {
        mainActivity.dispatcher = dVar;
    }

    public static void c(MainActivity mainActivity, C1830s1 c1830s1) {
        mainActivity.locationActionCreator = c1830s1;
    }

    public static void d(MainActivity mainActivity, q<LocationState> qVar) {
        mainActivity.locationDispatcher = qVar;
    }

    public static void e(MainActivity mainActivity, G1 g1) {
        mainActivity.sharedActionCreator = g1;
    }

    public static void f(MainActivity mainActivity, MainScreenStore mainScreenStore) {
        mainActivity.sharedStore = mainScreenStore;
    }
}
