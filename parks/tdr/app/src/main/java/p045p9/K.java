package p045p9;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.GoodsBarcodeScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.main.buy.GoodsBarcodeScanActivity;

/* JADX INFO: compiled from: GoodsBarcodeScanActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class K {
    public static void a(GoodsBarcodeScanActivity goodsBarcodeScanActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        goodsBarcodeScanActivity.dispatchingAndroidInjector = dispatchingAndroidInjector;
    }

    public static void b(GoodsBarcodeScanActivity goodsBarcodeScanActivity, GoodsBarcodeScanScreenStore goodsBarcodeScanScreenStore) {
        goodsBarcodeScanActivity.sharedStore = goodsBarcodeScanScreenStore;
    }
}
