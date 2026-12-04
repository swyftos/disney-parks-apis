package jp.tokyodisneyresort.portalapp.ui.details;

import D8.DetailScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.DetailScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.details.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommonDetailView_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C1128v {
    public static void a(AbstractC1127u abstractC1127u, p070x8.D d) {
        abstractC1127u.facilityActionCreator = d;
    }

    public static void b(AbstractC1127u abstractC1127u, p066w8.q<DetailScreen> qVar) {
        abstractC1127u.facilityDispatcher = qVar;
    }

    public static void c(AbstractC1127u abstractC1127u, DetailScreenStoreWrapper detailScreenStoreWrapper) {
        abstractC1127u.facilityStoreWrapper = detailScreenStoreWrapper;
    }

    public static void d(AbstractC1127u abstractC1127u, w7.U u) {
        abstractC1127u.gaTracker = u;
    }

    public static void e(AbstractC1127u abstractC1127u, LocationStoreWrapper locationStoreWrapper) {
        abstractC1127u.locationStoreWrapper = locationStoreWrapper;
    }

    public static void f(AbstractC1127u abstractC1127u, UserStoreWrapper userStoreWrapper) {
        abstractC1127u.userStoreWrapper = userStoreWrapper;
    }
}
