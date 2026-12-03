package D8;

import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.main.list.PerTabSortTypes;
import p020h9.FacilityFilterPredicator;

/* JADX INFO: compiled from: ListModeStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class r extends r7.a<C0315q> {
    public final hc.a<u7.a> b;
    public final hc.a<List<? extends p058ta.g>> c;
    public final hc.a<O7.N> d;
    public final hc.a<O7.N> e;
    public final hc.a<p058ta.h> f;
    public final hc.a<PerTabSortTypes> g;
    public final hc.a<List<? extends P7.a>> h;
    public final hc.a<List<? extends P7.a>> i;
    public final hc.a<LatLng> j;
    public final hc.a<FacilityFilterPredicator> k;

    public r() {
        ((r7.a) this).a = new C0315q();
        this.b = hc.a.B();
        this.c = hc.a.B();
        this.d = hc.a.B();
        this.e = hc.a.B();
        this.f = hc.a.C(((C0315q) ((r7.a) this).a).getSelectedTab());
        this.g = hc.a.B();
        this.h = hc.a.B();
        this.i = hc.a.B();
        this.j = hc.a.B();
        this.k = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0315q a() {
        C0315q c0315q = new C0315q();
        c0315q.r(((C0315q) ((r7.a) this).a).getRequestStatus());
        c0315q.m(((C0315q) ((r7.a) this).a).c());
        c0315q.q(((C0315q) ((r7.a) this).a).getLocationPark());
        c0315q.s(((C0315q) ((r7.a) this).a).getSelectedPark());
        c0315q.u(((C0315q) ((r7.a) this).a).getSelectedTab());
        c0315q.t(((C0315q) ((r7.a) this).a).getSelectedSortTypes());
        c0315q.l(((C0315q) ((r7.a) this).a).b());
        c0315q.n(((C0315q) ((r7.a) this).a).d());
        c0315q.p(((C0315q) ((r7.a) this).a).getLatLng());
        c0315q.o(((C0315q) ((r7.a) this).a).getFacilityFilterPredicator());
        return c0315q;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(C0315q c0315q) {
        if (c0315q.getRequestStatus() != null && (((C0315q) ((r7.a) this).a).getRequestStatus() == null || !((C0315q) ((r7.a) this).a).getRequestStatus().equals(c0315q.getRequestStatus()))) {
            ((C0315q) ((r7.a) this).a).r(c0315q.getRequestStatus());
            this.b.e(c0315q.getRequestStatus());
        }
        if (c0315q.c() != null && (((C0315q) ((r7.a) this).a).c() == null || !((C0315q) ((r7.a) this).a).c().equals(c0315q.c()))) {
            ((C0315q) ((r7.a) this).a).m(c0315q.c());
            this.c.e(c0315q.c());
        }
        if (c0315q.getLocationPark() != null && (((C0315q) ((r7.a) this).a).getLocationPark() == null || !((C0315q) ((r7.a) this).a).getLocationPark().equals(c0315q.getLocationPark()))) {
            ((C0315q) ((r7.a) this).a).q(c0315q.getLocationPark());
            this.d.e(c0315q.getLocationPark());
        }
        if (c0315q.getSelectedPark() != null && (((C0315q) ((r7.a) this).a).getSelectedPark() == null || !((C0315q) ((r7.a) this).a).getSelectedPark().equals(c0315q.getSelectedPark()))) {
            ((C0315q) ((r7.a) this).a).s(c0315q.getSelectedPark());
            this.e.e(c0315q.getSelectedPark());
        }
        if (c0315q.getSelectedTab() != null && (((C0315q) ((r7.a) this).a).getSelectedTab() == null || !((C0315q) ((r7.a) this).a).getSelectedTab().equals(c0315q.getSelectedTab()))) {
            ((C0315q) ((r7.a) this).a).u(c0315q.getSelectedTab());
            this.f.e(c0315q.getSelectedTab());
        }
        if (c0315q.getSelectedSortTypes() != null && (((C0315q) ((r7.a) this).a).getSelectedSortTypes() == null || !((C0315q) ((r7.a) this).a).getSelectedSortTypes().equals(c0315q.getSelectedSortTypes()))) {
            ((C0315q) ((r7.a) this).a).t(c0315q.getSelectedSortTypes());
            this.g.e(c0315q.getSelectedSortTypes());
        }
        if (c0315q.b() != null && (((C0315q) ((r7.a) this).a).b() == null || !((C0315q) ((r7.a) this).a).b().equals(c0315q.b()))) {
            ((C0315q) ((r7.a) this).a).l(c0315q.b());
            this.h.e(c0315q.b());
        }
        if (c0315q.d() != null && (((C0315q) ((r7.a) this).a).d() == null || !((C0315q) ((r7.a) this).a).d().equals(c0315q.d()))) {
            ((C0315q) ((r7.a) this).a).n(c0315q.d());
            this.i.e(c0315q.d());
        }
        if (c0315q.getLatLng() != null && (((C0315q) ((r7.a) this).a).getLatLng() == null || !((C0315q) ((r7.a) this).a).getLatLng().equals(c0315q.getLatLng()))) {
            ((C0315q) ((r7.a) this).a).p(c0315q.getLatLng());
            this.j.e(c0315q.getLatLng());
        }
        if (c0315q.getFacilityFilterPredicator() != null) {
            if (((C0315q) ((r7.a) this).a).getFacilityFilterPredicator() == null || !((C0315q) ((r7.a) this).a).getFacilityFilterPredicator().equals(c0315q.getFacilityFilterPredicator())) {
                ((C0315q) ((r7.a) this).a).o(c0315q.getFacilityFilterPredicator());
                this.k.e(c0315q.getFacilityFilterPredicator());
            }
        }
    }
}
