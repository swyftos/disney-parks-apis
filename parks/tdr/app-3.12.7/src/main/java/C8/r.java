package C8;

import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.main.list.PerTabSortTypes;
import p089g9.FacilityFilterPredicator;

/* JADX INFO: compiled from: ListModeStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class r extends p178n7.a<C0758q> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<p217q7.a> f1322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<List<? extends p246sa.g>> f1323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<L7.N> f1324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hc.a<L7.N> f1325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hc.a<p246sa.h> f1326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final hc.a<PerTabSortTypes> f1327g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final hc.a<List<? extends M7.a>> f1328h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final hc.a<List<? extends M7.a>> f1329i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final hc.a<LatLng> f1330j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final hc.a<FacilityFilterPredicator> f1331k;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [C8.q, T] */
    public r() {
        this.f48859a = new C0758q();
        this.f1322b = hc.a.B();
        this.f1323c = hc.a.B();
        this.f1324d = hc.a.B();
        this.f1325e = hc.a.B();
        this.f1326f = hc.a.C(((C0758q) this.f48859a).getSelectedTab());
        this.f1327g = hc.a.B();
        this.f1328h = hc.a.B();
        this.f1329i = hc.a.B();
        this.f1330j = hc.a.B();
        this.f1331k = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0758q a() {
        C0758q c0758q = new C0758q();
        c0758q.r(((C0758q) this.f48859a).getRequestStatus());
        c0758q.m(((C0758q) this.f48859a).c());
        c0758q.q(((C0758q) this.f48859a).getLocationPark());
        c0758q.s(((C0758q) this.f48859a).getSelectedPark());
        c0758q.u(((C0758q) this.f48859a).getSelectedTab());
        c0758q.t(((C0758q) this.f48859a).getSelectedSortTypes());
        c0758q.l(((C0758q) this.f48859a).b());
        c0758q.n(((C0758q) this.f48859a).d());
        c0758q.p(((C0758q) this.f48859a).getLatLng());
        c0758q.o(((C0758q) this.f48859a).getFacilityFilterPredicator());
        return c0758q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(C0758q c0758q) {
        if (c0758q.getRequestStatus() != null && (((C0758q) this.f48859a).getRequestStatus() == null || !((C0758q) this.f48859a).getRequestStatus().equals(c0758q.getRequestStatus()))) {
            ((C0758q) this.f48859a).r(c0758q.getRequestStatus());
            this.f1322b.e(c0758q.getRequestStatus());
        }
        if (c0758q.c() != null && (((C0758q) this.f48859a).c() == null || !((C0758q) this.f48859a).c().equals(c0758q.c()))) {
            ((C0758q) this.f48859a).m(c0758q.c());
            this.f1323c.e(c0758q.c());
        }
        if (c0758q.getLocationPark() != null && (((C0758q) this.f48859a).getLocationPark() == null || !((C0758q) this.f48859a).getLocationPark().equals(c0758q.getLocationPark()))) {
            ((C0758q) this.f48859a).q(c0758q.getLocationPark());
            this.f1324d.e(c0758q.getLocationPark());
        }
        if (c0758q.getSelectedPark() != null && (((C0758q) this.f48859a).getSelectedPark() == null || !((C0758q) this.f48859a).getSelectedPark().equals(c0758q.getSelectedPark()))) {
            ((C0758q) this.f48859a).s(c0758q.getSelectedPark());
            this.f1325e.e(c0758q.getSelectedPark());
        }
        if (c0758q.getSelectedTab() != null && (((C0758q) this.f48859a).getSelectedTab() == null || !((C0758q) this.f48859a).getSelectedTab().equals(c0758q.getSelectedTab()))) {
            ((C0758q) this.f48859a).u(c0758q.getSelectedTab());
            this.f1326f.e(c0758q.getSelectedTab());
        }
        if (c0758q.getSelectedSortTypes() != null && (((C0758q) this.f48859a).getSelectedSortTypes() == null || !((C0758q) this.f48859a).getSelectedSortTypes().equals(c0758q.getSelectedSortTypes()))) {
            ((C0758q) this.f48859a).t(c0758q.getSelectedSortTypes());
            this.f1327g.e(c0758q.getSelectedSortTypes());
        }
        if (c0758q.b() != null && (((C0758q) this.f48859a).b() == null || !((C0758q) this.f48859a).b().equals(c0758q.b()))) {
            ((C0758q) this.f48859a).l(c0758q.b());
            this.f1328h.e(c0758q.b());
        }
        if (c0758q.d() != null && (((C0758q) this.f48859a).d() == null || !((C0758q) this.f48859a).d().equals(c0758q.d()))) {
            ((C0758q) this.f48859a).n(c0758q.d());
            this.f1329i.e(c0758q.d());
        }
        if (c0758q.getLatLng() != null && (((C0758q) this.f48859a).getLatLng() == null || !((C0758q) this.f48859a).getLatLng().equals(c0758q.getLatLng()))) {
            ((C0758q) this.f48859a).p(c0758q.getLatLng());
            this.f1330j.e(c0758q.getLatLng());
        }
        if (c0758q.getFacilityFilterPredicator() != null) {
            if (((C0758q) this.f48859a).getFacilityFilterPredicator() == null || !((C0758q) this.f48859a).getFacilityFilterPredicator().equals(c0758q.getFacilityFilterPredicator())) {
                ((C0758q) this.f48859a).o(c0758q.getFacilityFilterPredicator());
                this.f1331k.e(c0758q.getFacilityFilterPredicator());
            }
        }
    }
}
