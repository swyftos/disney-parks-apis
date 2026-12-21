package p193o9;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.GoodsBarcodeScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.main.buy.GoodsBarcodeScanActivity;

/* JADX INFO: compiled from: GoodsBarcodeScanActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class K {
    public static void a(GoodsBarcodeScanActivity goodsBarcodeScanActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        goodsBarcodeScanActivity.dispatchingAndroidInjector = dispatchingAndroidInjector;
    }

    public static void b(GoodsBarcodeScanActivity goodsBarcodeScanActivity, GoodsBarcodeScanScreenStore goodsBarcodeScanScreenStore) {
        goodsBarcodeScanActivity.sharedStore = goodsBarcodeScanScreenStore;
    }
}
