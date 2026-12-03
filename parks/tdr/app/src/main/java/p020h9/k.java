package p020h9;

import D8.C0313o;
import jp.tokyodisneyresort.portalapp.flux.stores.FilterStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.filter.FilterActivity;
import p066w8.q;
import p070x8.D0;

/* JADX INFO: compiled from: FilterActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class k {
    public static void a(FilterActivity filterActivity, D0 d0) {
        filterActivity.actionCreator = d0;
    }

    public static void b(FilterActivity filterActivity, q<C0313o> qVar) {
        filterActivity.asyncDispatcher = qVar;
    }

    public static void c(FilterActivity filterActivity, FilterStoreWrapper filterStoreWrapper) {
        filterActivity.storeWrapper = filterStoreWrapper;
    }
}
