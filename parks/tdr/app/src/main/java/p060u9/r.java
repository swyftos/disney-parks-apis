package p060u9;

import D8.OtherTabContent;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.OtherTabContentStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import p066w8.q;
import p070x8.C1721d3;
import w7.U;

/* JADX INFO: compiled from: OthersTabContentView_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class r {
    public static void a(q qVar, C1721d3 c1721d3) {
        qVar.actionCreator = c1721d3;
    }

    public static void b(q qVar, q<OtherTabContent> qVar2) {
        qVar.asyncDispatcher = qVar2;
    }

    public static void c(q qVar, U u) {
        qVar.gaTracker = u;
    }

    public static void d(q qVar, LocationStoreWrapper locationStoreWrapper) {
        qVar.locationWrapper = locationStoreWrapper;
    }

    public static void e(q qVar, OtherTabContentStoreWrapper otherTabContentStoreWrapper) {
        qVar.storeWrapper = otherTabContentStoreWrapper;
    }

    public static void f(q qVar, UserStoreWrapper userStoreWrapper) {
        qVar.userStoreWrapper = userStoreWrapper;
    }
}
