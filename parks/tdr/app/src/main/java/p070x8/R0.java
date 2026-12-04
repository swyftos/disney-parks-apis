package p070x8;

import A8.EnumC0293z;
import D8.C0315q;
import O7.N;
import O7.l;
import P7.a;
import T7.f;
import U7.C1952v;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.main.list.PerTabSortTypes;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p020h9.FacilityFilterPredicator;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.collections.U;
import p032kotlin.jvm.internal.C1346t;
import p058ta.g;
import p066w8.h;

/* JADX INFO: compiled from: ListModeActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001bJ\u0019\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012¢\u0006\u0004\b\u001d\u0010\u0018J)\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b \u0010!J/\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006¢\u0006\u0004\b\"\u0010#J!\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lx8/R0;", "", "LT7/f;", "facilityLogic", "<init>", "(LT7/f;)V", "", "LP7/a;", "k", "()Ljava/util/List;", "LO7/N;", "selectedPark", "Lta/h;", "selectedTab", "Lta/g;", "sortTypes", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "Lkotlin/Function0;", "Lw8/h;", "LD8/q;", "v", "(LO7/N;Lta/h;Ljava/util/List;Lcom/google/android/gms/maps/model/LatLng;)LKa/a;", "p", "()LKa/a;", "parkType", "t", "(LO7/N;)LKa/a;", "n", "i", "tab", "selectedSortType", "x", "(Lta/h;Lta/g;)LKa/a;", "l", "(Lcom/google/android/gms/maps/model/LatLng;Ljava/util/List;)LKa/a;", "Lh9/b;", "facilityFilterPredicator", "r", "(Lh9/b;)LKa/a;", "a", "LT7/f;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class R0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final f facilityLogic;

    public R0(f facilityLogic) {
        C1346t.f(facilityLogic, "facilityLogic");
        this.facilityLogic = facilityLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h j() {
        return new h(new C0315q(null, null, null, null, null, null, null, null, null, null, 1023, null), EnumC0293z.UPDATE_FACILITIES);
    }

    private final List<a> k() {
        List listQ = f.q(this.facilityLogic, C1314j.l0(l.values()), (N) null, 2, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            a aVar = (a) obj;
            if (!U.g(l.b, l.c, l.d).contains(C1952v.c(aVar)) || !aVar.ib()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h m(List list, R0 r0, LatLng latLng) {
        return new h(new C0315q(u7.a.d, list, null, null, null, null, r0.k(), null, latLng, null, 700, null), EnumC0293z.REFRESH_FACILITIES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h o(N n) {
        return new h(new C0315q(null, null, null, n, null, null, null, null, null, null, 1015, null), EnumC0293z.UPDATE_PARK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h q(R0 r0) {
        return new h(new C0315q(null, null, null, null, null, null, r0.k(), null, null, null, 959, null), EnumC0293z.UPDATE_ALL_FACILITIES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h s(FacilityFilterPredicator facilityFilterPredicator) {
        return new h(new C0315q(null, null, null, null, null, null, null, null, null, facilityFilterPredicator, 511, null), EnumC0293z.UPDATE_FACILITY_FILTER_PREDICATOR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h u(N n) {
        return new h(new C0315q(null, null, n, null, null, null, null, null, null, null, 1019, null), EnumC0293z.UPDATE_LOCATION_PARK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h w(List list, N n, p058ta.h hVar, LatLng latLng) {
        return new h(new C0315q(null, list, null, n, hVar, null, null, null, latLng, null, 741, null), EnumC0293z.UPDATE_NECESSARY_VALUES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h y(p058ta.h hVar, g gVar) {
        PerTabSortTypes perTabSortTypes = new PerTabSortTypes(null, null, null, null, null, 31, null);
        perTabSortTypes.d(hVar, gVar);
        return new h(new C0315q(null, null, null, null, hVar, perTabSortTypes, null, null, null, null, 975, null), EnumC0293z.UPDATE_SORT_TYPE);
    }

    public final Ka.a<h<C0315q>> i() {
        return new Ka.a() { // from class: x8.Q0
            @Override // Ka.a
            public final Object invoke() {
                return R0.j();
            }
        };
    }

    public final Ka.a<h<C0315q>> l(final LatLng latLng, final List<? extends g> sortTypes) {
        C1346t.f(latLng, "latLng");
        C1346t.f(sortTypes, "sortTypes");
        return new Ka.a() { // from class: x8.K0
            @Override // Ka.a
            public final Object invoke() {
                return R0.m(sortTypes, this, latLng);
            }
        };
    }

    public final Ka.a<h<C0315q>> n(final N selectedPark) {
        C1346t.f(selectedPark, "selectedPark");
        return new Ka.a() { // from class: x8.N0
            @Override // Ka.a
            public final Object invoke() {
                return R0.o(selectedPark);
            }
        };
    }

    public final Ka.a<h<C0315q>> p() {
        return new Ka.a() { // from class: x8.P0
            @Override // Ka.a
            public final Object invoke() {
                return R0.q(this.a);
            }
        };
    }

    public final Ka.a<h<C0315q>> r(final FacilityFilterPredicator facilityFilterPredicator) {
        C1346t.f(facilityFilterPredicator, "facilityFilterPredicator");
        return new Ka.a() { // from class: x8.L0
            @Override // Ka.a
            public final Object invoke() {
                return R0.s(facilityFilterPredicator);
            }
        };
    }

    public final Ka.a<h<C0315q>> t(final N parkType) {
        C1346t.f(parkType, "parkType");
        return new Ka.a() { // from class: x8.J0
            @Override // Ka.a
            public final Object invoke() {
                return R0.u(parkType);
            }
        };
    }

    public final Ka.a<h<C0315q>> v(final N selectedPark, final p058ta.h selectedTab, final List<? extends g> sortTypes, final LatLng latLng) {
        C1346t.f(selectedPark, "selectedPark");
        C1346t.f(selectedTab, "selectedTab");
        C1346t.f(sortTypes, "sortTypes");
        C1346t.f(latLng, "latLng");
        return new Ka.a() { // from class: x8.O0
            @Override // Ka.a
            public final Object invoke() {
                return R0.w(sortTypes, selectedPark, selectedTab, latLng);
            }
        };
    }

    public final Ka.a<h<C0315q>> x(final p058ta.h tab, final g selectedSortType) {
        C1346t.f(tab, "tab");
        C1346t.f(selectedSortType, "selectedSortType");
        return new Ka.a() { // from class: x8.M0
            @Override // Ka.a
            public final Object invoke() {
                return R0.y(tab, selectedSortType);
            }
        };
    }
}
