package p296w8;

import C8.C0758q;
import L7.EnumC1451l;
import L7.N;
import M7.a;
import Q7.f;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.main.list.PerTabSortTypes;
import p089g9.FacilityFilterPredicator;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4448t;
import p246sa.g;
import p246sa.h;
import p283v8.i;
import p311xa.C5750w;
import p335z8.EnumC5821z;

/* JADX INFO: compiled from: ListModeActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001bJ\u0019\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012¢\u0006\u0004\b\u001d\u0010\u0018J)\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b \u0010!J/\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006¢\u0006\u0004\b\"\u0010#J!\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lw8/V0;", "", "LQ7/f;", "facilityLogic", "<init>", "(LQ7/f;)V", "", "LM7/a;", "k", "()Ljava/util/List;", "LL7/N;", "selectedPark", "Lsa/h;", "selectedTab", "Lsa/g;", "sortTypes", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "Lkotlin/Function0;", "Lv8/i;", "LC8/q;", "v", "(LL7/N;Lsa/h;Ljava/util/List;Lcom/google/android/gms/maps/model/LatLng;)LKa/a;", "p", "()LKa/a;", "parkType", "t", "(LL7/N;)LKa/a;", "n", "i", "tab", "selectedSortType", "x", "(Lsa/h;Lsa/g;)LKa/a;", "l", "(Lcom/google/android/gms/maps/model/LatLng;Ljava/util/List;)LKa/a;", "Lg9/b;", "facilityFilterPredicator", "r", "(Lg9/b;)LKa/a;", "a", "LQ7/f;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class V0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f facilityLogic;

    public V0(f facilityLogic) {
        C4448t.f(facilityLogic, "facilityLogic");
        this.facilityLogic = facilityLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i j() {
        return new i(new C0758q(null, null, null, null, null, null, null, null, null, null, 1023, null), EnumC5821z.UPDATE_FACILITIES);
    }

    private final List<a> k() {
        List listS = f.s(this.facilityLogic, C4416j.l0(EnumC1451l.values()), null, 2, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            a aVar = (a) obj;
            if (!U.g(EnumC1451l.ATTRACTION, EnumC1451l.ENTERTAINMENT, EnumC1451l.GREETING).contains(C5750w.c(aVar)) || !aVar.sb()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i m(List list, V0 v10, LatLng latLng) {
        return new i(new C0758q(p217q7.a.SUCCEEDED, list, null, null, null, null, v10.k(), null, latLng, null, 700, null), EnumC5821z.REFRESH_FACILITIES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i o(N n10) {
        return new i(new C0758q(null, null, null, n10, null, null, null, null, null, null, 1015, null), EnumC5821z.UPDATE_PARK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i q(V0 v10) {
        return new i(new C0758q(null, null, null, null, null, null, v10.k(), null, null, null, 959, null), EnumC5821z.UPDATE_ALL_FACILITIES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i s(FacilityFilterPredicator facilityFilterPredicator) {
        return new i(new C0758q(null, null, null, null, null, null, null, null, null, facilityFilterPredicator, 511, null), EnumC5821z.UPDATE_FACILITY_FILTER_PREDICATOR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i u(N n10) {
        return new i(new C0758q(null, null, n10, null, null, null, null, null, null, null, 1019, null), EnumC5821z.UPDATE_LOCATION_PARK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i w(List list, N n10, h hVar, LatLng latLng) {
        return new i(new C0758q(null, list, null, n10, hVar, null, null, null, latLng, null, 741, null), EnumC5821z.UPDATE_NECESSARY_VALUES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final i y(h hVar, g gVar) {
        PerTabSortTypes perTabSortTypes = new PerTabSortTypes(null, null, null, null, null, 31, null);
        perTabSortTypes.d(hVar, gVar);
        List list = null;
        LatLng latLng = null;
        FacilityFilterPredicator facilityFilterPredicator = null;
        Object[] objArr = 0 == true ? 1 : 0;
        return new i(new C0758q(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, hVar, perTabSortTypes, objArr, list, latLng, facilityFilterPredicator, 975, null), EnumC5821z.UPDATE_SORT_TYPE);
    }

    public final Ka.a<i<C0758q>> i() {
        return new Ka.a() { // from class: w8.U0
            @Override // Ka.a
            public final Object invoke() {
                return V0.j();
            }
        };
    }

    public final Ka.a<i<C0758q>> l(final LatLng latLng, final List<? extends g> sortTypes) {
        C4448t.f(latLng, "latLng");
        C4448t.f(sortTypes, "sortTypes");
        return new Ka.a() { // from class: w8.O0
            @Override // Ka.a
            public final Object invoke() {
                return V0.m(sortTypes, this, latLng);
            }
        };
    }

    public final Ka.a<i<C0758q>> n(final N selectedPark) {
        C4448t.f(selectedPark, "selectedPark");
        return new Ka.a() { // from class: w8.R0
            @Override // Ka.a
            public final Object invoke() {
                return V0.o(selectedPark);
            }
        };
    }

    public final Ka.a<i<C0758q>> p() {
        return new Ka.a() { // from class: w8.T0
            @Override // Ka.a
            public final Object invoke() {
                return V0.q(this.f58807a);
            }
        };
    }

    public final Ka.a<i<C0758q>> r(final FacilityFilterPredicator facilityFilterPredicator) {
        C4448t.f(facilityFilterPredicator, "facilityFilterPredicator");
        return new Ka.a() { // from class: w8.P0
            @Override // Ka.a
            public final Object invoke() {
                return V0.s(facilityFilterPredicator);
            }
        };
    }

    public final Ka.a<i<C0758q>> t(final N parkType) {
        C4448t.f(parkType, "parkType");
        return new Ka.a() { // from class: w8.N0
            @Override // Ka.a
            public final Object invoke() {
                return V0.u(parkType);
            }
        };
    }

    public final Ka.a<i<C0758q>> v(final N selectedPark, final h selectedTab, final List<? extends g> sortTypes, final LatLng latLng) {
        C4448t.f(selectedPark, "selectedPark");
        C4448t.f(selectedTab, "selectedTab");
        C4448t.f(sortTypes, "sortTypes");
        C4448t.f(latLng, "latLng");
        return new Ka.a() { // from class: w8.S0
            @Override // Ka.a
            public final Object invoke() {
                return V0.w(sortTypes, selectedPark, selectedTab, latLng);
            }
        };
    }

    public final Ka.a<i<C0758q>> x(final h tab, final g selectedSortType) {
        C4448t.f(tab, "tab");
        C4448t.f(selectedSortType, "selectedSortType");
        return new Ka.a() { // from class: w8.Q0
            @Override // Ka.a
            public final Object invoke() {
                return V0.y(tab, selectedSortType);
            }
        };
    }
}
