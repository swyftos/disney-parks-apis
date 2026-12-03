package D8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup;
import p020h9.FacilityFilterPredicator;
import p020h9.PerTabFilterPredicators;

/* JADX INFO: renamed from: D8.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FilterStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0314p extends r7.a<C0313o> {
    public final hc.a<u7.a> b;
    public final hc.a<List<? extends p079za.q<? extends O7.l, ? extends List<? extends FacilityFilterGroup>>>> c;
    public final hc.a<p058ta.h> d;
    public final hc.a<PerTabFilterPredicators> e;
    public final hc.a<FacilityFilterPredicator> f;
    public final hc.a<List<? extends P7.a>> g;
    public final hc.a<Integer> h;

    public C0314p() {
        ((r7.a) this).a = new C0313o();
        this.b = hc.a.B();
        this.c = hc.a.B();
        this.d = hc.a.B();
        this.e = hc.a.B();
        this.f = hc.a.B();
        this.g = hc.a.B();
        this.h = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0313o a() {
        C0313o c0313o = new C0313o();
        c0313o.m(((C0313o) ((r7.a) this).a).getRequestStatus());
        c0313o.j(((C0313o) ((r7.a) this).a).c());
        c0313o.n(((C0313o) ((r7.a) this).a).getSelectedTab());
        c0313o.k(((C0313o) ((r7.a) this).a).getFilterPredicators());
        c0313o.o(((C0313o) ((r7.a) this).a).getSupposeFilterPredicator());
        c0313o.i(((C0313o) ((r7.a) this).a).b());
        c0313o.l(((C0313o) ((r7.a) this).a).getFilteredSize());
        return c0313o;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(C0313o c0313o) {
        if (c0313o.getRequestStatus() != null && (((C0313o) ((r7.a) this).a).getRequestStatus() == null || !((C0313o) ((r7.a) this).a).getRequestStatus().equals(c0313o.getRequestStatus()))) {
            ((C0313o) ((r7.a) this).a).m(c0313o.getRequestStatus());
            this.b.e(c0313o.getRequestStatus());
        }
        if (c0313o.c() != null && (((C0313o) ((r7.a) this).a).c() == null || !((C0313o) ((r7.a) this).a).c().equals(c0313o.c()))) {
            ((C0313o) ((r7.a) this).a).j(c0313o.c());
            this.c.e(c0313o.c());
        }
        if (c0313o.getSelectedTab() != null && (((C0313o) ((r7.a) this).a).getSelectedTab() == null || !((C0313o) ((r7.a) this).a).getSelectedTab().equals(c0313o.getSelectedTab()))) {
            ((C0313o) ((r7.a) this).a).n(c0313o.getSelectedTab());
            this.d.e(c0313o.getSelectedTab());
        }
        if (c0313o.getFilterPredicators() != null && (((C0313o) ((r7.a) this).a).getFilterPredicators() == null || !((C0313o) ((r7.a) this).a).getFilterPredicators().equals(c0313o.getFilterPredicators()))) {
            ((C0313o) ((r7.a) this).a).k(c0313o.getFilterPredicators());
            this.e.e(c0313o.getFilterPredicators());
        }
        if (c0313o.getSupposeFilterPredicator() != null && (((C0313o) ((r7.a) this).a).getSupposeFilterPredicator() == null || !((C0313o) ((r7.a) this).a).getSupposeFilterPredicator().equals(c0313o.getSupposeFilterPredicator()))) {
            ((C0313o) ((r7.a) this).a).o(c0313o.getSupposeFilterPredicator());
            this.f.e(c0313o.getSupposeFilterPredicator());
        }
        if (c0313o.b() != null && (((C0313o) ((r7.a) this).a).b() == null || !((C0313o) ((r7.a) this).a).b().equals(c0313o.b()))) {
            ((C0313o) ((r7.a) this).a).i(c0313o.b());
            this.g.e(c0313o.b());
        }
        if (((C0313o) ((r7.a) this).a).getFilteredSize() != c0313o.getFilteredSize()) {
            ((C0313o) ((r7.a) this).a).l(c0313o.getFilteredSize());
            this.h.e(Integer.valueOf(c0313o.getFilteredSize()));
        }
    }
}
