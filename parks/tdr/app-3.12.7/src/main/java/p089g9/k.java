package p089g9;

import C8.C0756o;
import jp.tokyodisneyresort.portalapp.flux.stores.FilterStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.filter.FilterActivity;
import p283v8.r;
import p296w8.H0;

/* JADX INFO: compiled from: FilterActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class k {
    public static void a(FilterActivity filterActivity, H0 h10) {
        filterActivity.actionCreator = h10;
    }

    public static void b(FilterActivity filterActivity, r<C0756o> rVar) {
        filterActivity.asyncDispatcher = rVar;
    }

    public static void c(FilterActivity filterActivity, FilterStoreWrapper filterStoreWrapper) {
        filterActivity.storeWrapper = filterStoreWrapper;
    }
}
