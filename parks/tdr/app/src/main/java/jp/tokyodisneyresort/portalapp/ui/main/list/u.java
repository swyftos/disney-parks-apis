package jp.tokyodisneyresort.portalapp.ui.main.list;

import D8.C0315q;
import jp.tokyodisneyresort.portalapp.flux.stores.FilterStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.ListModeStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import p070x8.R0;
import w7.U;

/* JADX INFO: compiled from: ListModeView_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class u {
    public static void a(ListModeView listModeView, R0 r0) {
        listModeView.actionCreator = r0;
    }

    public static void b(ListModeView listModeView, p066w8.q<C0315q> qVar) {
        listModeView.asyncDispatcher = qVar;
    }

    public static void c(ListModeView listModeView, FilterStoreWrapper filterStoreWrapper) {
        listModeView.filterStoreWrapper = filterStoreWrapper;
    }

    public static void d(ListModeView listModeView, U u) {
        listModeView.gaTracker = u;
    }

    public static void e(ListModeView listModeView, LocationStoreWrapper locationStoreWrapper) {
        listModeView.locationStoreWrapper = locationStoreWrapper;
    }

    public static void f(ListModeView listModeView, ListModeStoreWrapper listModeStoreWrapper) {
        listModeView.storeWrapper = listModeStoreWrapper;
    }
}
