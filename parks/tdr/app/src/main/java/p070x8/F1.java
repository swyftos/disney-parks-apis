package p070x8;

import D8.MainMapScreen;
import Ea.b;
import Ka.l;
import O7.N;
import P7.e;
import T7.f;
import U7.C1939o0;
import U7.C1952v;
import a8.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityScheduleResponse;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p020h9.FacilityFilterPredicator;
import p032kotlin.Metadata;
import p032kotlin.collections.U;
import p032kotlin.jvm.internal.C1346t;
import p042o9.N1;
import p066w8.h;
import p066w8.i;
import p079za.w;
import retrofit2.Response;

/* JADX INFO: compiled from: MainMapActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001/B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJG\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\u0004\b \u0010\u001fJ\u0019\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\u0004\b!\u0010\u001fJ\u0019\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\u0004\b\"\u0010\u001fJ\u0019\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\u0004\b#\u0010\u001fJ!\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b$\u0010%J#\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J!\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\u0004\b.\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, d2 = {"Lx8/F1;", "", "LT7/f;", "facilityLogic", "La8/c;", "clusterItemCreator", "Lg8/f;", "parkLogic", "<init>", "(LT7/f;La8/c;Lg8/f;)V", "Lta/h;", "tab", "Lh9/b;", "filter", "", "LP7/e;", "reservations", "LO7/N;", "parkDisplayed", "Lg8/a;", "openState", "Lkotlin/Function0;", "Lw8/h;", "LD8/w;", "F", "(Lta/h;Lh9/b;Ljava/util/List;LO7/N;Lg8/a;)LKa/a;", "", "canShowRestroomMarkers", "x", "(Z)LKa/a;", "v", "()LKa/a;", "z", "p", "r", "t", "D", "(Lta/h;)LKa/a;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "clusterItem", "B", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)LKa/a;", "Lo9/N1;", "displayMode", "l", "(Lo9/N1;)LKa/a;", "n", "a", "LT7/f;", "b", "La8/c;", "c", "Lg8/f;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class F1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final c clusterItemCreator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final g8.f parkLogic;

    /* JADX INFO: compiled from: MainMapActionCreator.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lx8/F1$a;", "Lw8/i;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "f", "g", "h", "i", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public enum a implements i {
        UPDATE_MAP_ITEMS,
        UPDATE_RESTROOMS,
        UPDATE_HOTELS,
        UPDATE_STATIONS,
        IGNORE,
        SELECT_TAB,
        SELECT_MAP_ITEM,
        CHANGE_DISPLAY_MODE,
        CLEAR_ERROR;

        private static final /* synthetic */ Ea.a k = b.a(a());
    }

    public F1(f facilityLogic, c clusterItemCreator, g8.f parkLogic) {
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(clusterItemCreator, "clusterItemCreator");
        C1346t.f(parkLogic, "parkLogic");
        this.facilityLogic = facilityLogic;
        this.clusterItemCreator = clusterItemCreator;
        this.parkLogic = parkLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h A(F1 f1) {
        return new h(new MainMapScreen(null, null, null, null, f1.facilityLogic.S(), null, null, null, null, 495, null), a.UPDATE_STATIONS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h C(TdrClusterItem tdrClusterItem) {
        return new h(new MainMapScreen(null, null, null, null, null, tdrClusterItem, null, null, null, 479, null), a.SELECT_MAP_ITEM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h E(p058ta.h hVar) {
        return new h(new MainMapScreen(null, null, null, null, null, null, hVar, null, null, 447, null), a.SELECT_TAB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final h G(F1 f1, p058ta.h hVar, FacilityFilterPredicator facilityFilterPredicator, List list, g8.a aVar, N n) {
        ArrayList arrayList = new ArrayList();
        List listQ = f.q(f1.facilityLogic, hVar.g(), (N) null, 2, (Object) null);
        l<P7.a, Boolean> lVarD = facilityFilterPredicator.d();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listQ) {
            if (((Boolean) lVarD.invoke(obj)).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        ArrayList<P7.c> arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            P7.a aVar2 = (P7.a) obj2;
            if (!U.g(O7.l.b, O7.l.c, O7.l.d).contains(C1952v.c(aVar2)) || !aVar2.ib()) {
                arrayList3.add(obj2);
            }
        }
        for (P7.c cVar : arrayList3) {
            P7.c cVar2 = cVar instanceof P7.c ? cVar : null;
            if (cVar2 != null) {
                arrayList.add(cVar2);
            }
        }
        if (hVar == p058ta.h.c && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                P7.c cVar3 = (e) it.next();
                P7.c cVar4 = cVar3 instanceof P7.c ? cVar3 : null;
                if (cVar4 != null) {
                    arrayList.add(cVar4);
                }
            }
        }
        return new h(new MainMapScreen(null, c.f(f1.clusterItemCreator, C1939o0.K(arrayList), aVar, n, false, 8, (Object) null), null, null, null, null, null, null, null, 509, null), a.UPDATE_MAP_ITEMS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h m(N1 n1) {
        return new h(new MainMapScreen(null, null, null, null, null, null, null, n1, null, 383, null), a.CHANGE_DISPLAY_MODE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h o() {
        return new h(new MainMapScreen(null, null, null, null, null, null, null, null, null, 511, null), a.CLEAR_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException */
    public static final h q(F1 f1) throws ServerErrorException, IOException {
        Response responseExecute = f1.facilityLogic.r().get().execute();
        if (responseExecute.code() != 200) {
            responseExecute = null;
        }
        if (responseExecute != null) {
            FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) responseExecute.body();
            if (facilitiesResponseV4 == null) {
                throw new ServerErrorException();
            }
            f1.facilityLogic.V(facilitiesResponseV4);
        }
        return new h(new MainMapScreen(null, null, null, null, null, null, null, null, null, 511, null), a.IGNORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException */
    public static final h s(F1 f1) throws ServerErrorException, IOException {
        Response responseExecute = f1.facilityLogic.o().requestFacilityConditions().execute();
        if (responseExecute.code() != 200) {
            responseExecute = null;
        }
        if (responseExecute != null) {
            FacilityConditionResponseV7 facilityConditionResponseV7 = (FacilityConditionResponseV7) responseExecute.body();
            if (facilityConditionResponseV7 == null) {
                throw new ServerErrorException();
            }
            f1.facilityLogic.X(facilityConditionResponseV7);
        }
        return new h(new MainMapScreen(null, null, null, null, null, null, null, null, null, 511, null), a.IGNORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException */
    public static final h u(F1 f1) throws ServerErrorException {
        FacilityScheduleResponse facilityScheduleResponse = (FacilityScheduleResponse) f1.facilityLogic.u().requestFacilitySchedules().execute().body();
        if (facilityScheduleResponse == null) {
            throw new ServerErrorException();
        }
        f1.facilityLogic.Z(facilityScheduleResponse);
        return new h(new MainMapScreen(null, null, null, null, null, null, null, null, null, 511, null), a.IGNORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h w(F1 f1) {
        return new h(new MainMapScreen(null, null, null, f1.facilityLogic.A(), null, null, null, null, null, 503, null), a.UPDATE_HOTELS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h y(F1 f1, boolean z) {
        return new h(new MainMapScreen(null, null, w.a(f1.facilityLogic.E(), Boolean.valueOf(z)), null, null, null, null, null, null, 507, null), a.UPDATE_RESTROOMS);
    }

    public final Ka.a<h<MainMapScreen>> B(final TdrClusterItem clusterItem) {
        return new Ka.a() { // from class: x8.w1
            @Override // Ka.a
            public final Object invoke() {
                return F1.C(clusterItem);
            }
        };
    }

    public final Ka.a<h<MainMapScreen>> D(final p058ta.h tab) {
        C1346t.f(tab, "tab");
        return new Ka.a() { // from class: x8.v1
            @Override // Ka.a
            public final Object invoke() {
                return F1.E(tab);
            }
        };
    }

    public final Ka.a<h<MainMapScreen>> F(final p058ta.h tab, final FacilityFilterPredicator filter, final List<? extends e> reservations, final N parkDisplayed, final g8.a openState) {
        C1346t.f(tab, "tab");
        C1346t.f(filter, "filter");
        C1346t.f(reservations, "reservations");
        C1346t.f(parkDisplayed, "parkDisplayed");
        C1346t.f(openState, "openState");
        return new Ka.a() { // from class: x8.u1
            @Override // Ka.a
            public final Object invoke() {
                return F1.G(this.a, tab, filter, reservations, openState, parkDisplayed);
            }
        };
    }

    public final Ka.a<h<MainMapScreen>> l(final N1 displayMode) {
        C1346t.f(displayMode, "displayMode");
        return new Ka.a() { // from class: x8.x1
            @Override // Ka.a
            public final Object invoke() {
                return F1.m(displayMode);
            }
        };
    }

    public final Ka.a<h<MainMapScreen>> n() {
        return new Ka.a() { // from class: x8.z1
            @Override // Ka.a
            public final Object invoke() {
                return F1.o();
            }
        };
    }

    public final Ka.a<h<MainMapScreen>> p() {
        return new Ka.a() { // from class: x8.y1
            @Override // Ka.a
            public final Object invoke() {
                return F1.q(this.a);
            }
        };
    }

    public final Ka.a<h<MainMapScreen>> r() {
        return new Ka.a() { // from class: x8.B1
            @Override // Ka.a
            public final Object invoke() {
                return F1.s(this.a);
            }
        };
    }

    public final Ka.a<h<MainMapScreen>> t() {
        return new Ka.a() { // from class: x8.C1
            @Override // Ka.a
            public final Object invoke() {
                return F1.u(this.a);
            }
        };
    }

    public final Ka.a<h<MainMapScreen>> v() {
        return new Ka.a() { // from class: x8.E1
            @Override // Ka.a
            public final Object invoke() {
                return F1.w(this.a);
            }
        };
    }

    public final Ka.a<h<MainMapScreen>> x(final boolean canShowRestroomMarkers) {
        return new Ka.a() { // from class: x8.D1
            @Override // Ka.a
            public final Object invoke() {
                return F1.y(this.a, canShowRestroomMarkers);
            }
        };
    }

    public final Ka.a<h<MainMapScreen>> z() {
        return new Ka.a() { // from class: x8.A1
            @Override // Ka.a
            public final Object invoke() {
                return F1.A(this.a);
            }
        };
    }
}
