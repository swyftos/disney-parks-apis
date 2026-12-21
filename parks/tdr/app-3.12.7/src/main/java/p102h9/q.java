package p102h9;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.FunderfulQRScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.funderful.FunderfulQRScanActivity;
import p283v8.d;
import p296w8.I0;

/* JADX INFO: compiled from: FunderfulQRScanActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class q {
    public static void a(FunderfulQRScanActivity funderfulQRScanActivity, I0 i10) {
        funderfulQRScanActivity.actionCreator = i10;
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
