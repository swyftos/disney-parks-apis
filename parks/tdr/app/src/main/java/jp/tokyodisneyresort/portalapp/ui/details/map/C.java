package jp.tokyodisneyresort.portalapp.ui.details.map;

import D8.LocationState;
import jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore;
import p070x8.C1830s1;
import p070x8.C1858y;

/* JADX INFO: compiled from: DetailMapActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C {
    public static void a(DetailMapActivity detailMapActivity, C1858y c1858y) {
        detailMapActivity.actionCreator = c1858y;
    }

    public static void b(DetailMapActivity detailMapActivity, p066w8.d dVar) {
        detailMapActivity.dispatcher = dVar;
    }

    public static void c(DetailMapActivity detailMapActivity, C1830s1 c1830s1) {
        detailMapActivity.locationActionCreator = c1830s1;
    }

    public static void d(DetailMapActivity detailMapActivity, p066w8.q<LocationState> qVar) {
        detailMapActivity.locationDispatcher = qVar;
    }

    public static void e(DetailMapActivity detailMapActivity, DetailMapScreenStore detailMapScreenStore) {
        detailMapActivity.sharedStore = detailMapScreenStore;
    }
}
