package p024ia;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessActivity;
import p066w8.d;
import p070x8.C1802o3;

/* JADX INFO: renamed from: ia.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0727e {
    public static void a(PremierAccessActivity premierAccessActivity, C1802o3 c1802o3) {
        premierAccessActivity.actionCreator = c1802o3;
    }

    public static void b(PremierAccessActivity premierAccessActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        premierAccessActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void c(PremierAccessActivity premierAccessActivity, d dVar) {
        premierAccessActivity.dispatcher = dVar;
    }

    public static void d(PremierAccessActivity premierAccessActivity, PremierAccessScreenStore premierAccessScreenStore) {
        premierAccessActivity.store = premierAccessScreenStore;
    }
}
