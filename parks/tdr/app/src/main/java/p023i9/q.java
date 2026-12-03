package p023i9;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.FunderfulQRScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.funderful.FunderfulQRScanActivity;
import p066w8.d;
import p070x8.E0;

/* JADX INFO: compiled from: FunderfulQRScanActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class q {
    public static void a(FunderfulQRScanActivity funderfulQRScanActivity, E0 e0) {
        funderfulQRScanActivity.actionCreator = e0;
    }

    public static void b(FunderfulQRScanActivity funderfulQRScanActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        funderfulQRScanActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void c(FunderfulQRScanActivity funderfulQRScanActivity, d dVar) {
        funderfulQRScanActivity.dispatcher = dVar;
    }

    public static void d(FunderfulQRScanActivity funderfulQRScanActivity, FunderfulQRScanScreenStore funderfulQRScanScreenStore) {
        funderfulQRScanActivity.store = funderfulQRScanScreenStore;
    }
}
