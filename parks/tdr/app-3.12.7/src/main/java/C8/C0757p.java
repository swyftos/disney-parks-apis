package C8;

import L7.EnumC1451l;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup;
import p089g9.FacilityFilterPredicator;
import p089g9.PerTabFilterPredicators;

/* JADX INFO: renamed from: C8.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FilterStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C0757p extends p178n7.a<C0756o> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<p217q7.a> f1305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<List<? extends p337za.q<? extends EnumC1451l, ? extends List<? extends FacilityFilterGroup>>>> f1306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<p246sa.h> f1307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hc.a<PerTabFilterPredicators> f1308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hc.a<FacilityFilterPredicator> f1309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final hc.a<List<? extends M7.a>> f1310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final hc.a<Integer> f1311h;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.o, T] */
    public C0757p() {
        this.f48859a = new C0756o();
        this.f1305b = hc.a.B();
        this.f1306c = hc.a.B();
        this.f1307d = hc.a.B();
        this.f1308e = hc.a.B();
        this.f1309f = hc.a.B();
        this.f1310g = hc.a.B();
        this.f1311h = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0756o a() {
        C0756o c0756o = new C0756o();
        c0756o.m(((C0756o) this.f48859a).getRequestStatus());
        c0756o.j(((C0756o) this.f48859a).c());
        c0756o.n(((C0756o) this.f48859a).getSelectedTab());
        c0756o.k(((C0756o) this.f48859a).getFilterPredicators());
        c0756o.o(((C0756o) this.f48859a).getSupposeFilterPredicator());
        c0756o.i(((C0756o) this.f48859a).b());
        c0756o.l(((C0756o) this.f48859a).getFilteredSize());
        return c0756o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(C0756o c0756o) {
        if (c0756o.getRequestStatus() != null && (((C0756o) this.f48859a).getRequestStatus() == null || !((C0756o) this.f48859a).getRequestStatus().equals(c0756o.getRequestStatus()))) {
            ((C0756o) this.f48859a).m(c0756o.getRequestStatus());
            this.f1305b.e(c0756o.getRequestStatus());
        }
        if (c0756o.c() != null && (((C0756o) this.f48859a).c() == null || !((C0756o) this.f48859a).c().equals(c0756o.c()))) {
            ((C0756o) this.f48859a).j(c0756o.c());
            this.f1306c.e(c0756o.c());
        }
        if (c0756o.getSelectedTab() != null && (((C0756o) this.f48859a).getSelectedTab() == null || !((C0756o) this.f48859a).getSelectedTab().equals(c0756o.getSelectedTab()))) {
            ((C0756o) this.f48859a).n(c0756o.getSelectedTab());
            this.f1307d.e(c0756o.getSelectedTab());
        }
        if (c0756o.getFilterPredicators() != null && (((C0756o) this.f48859a).getFilterPredicators() == null || !((C0756o) this.f48859a).getFilterPredicators().equals(c0756o.getFilterPredicators()))) {
            ((C0756o) this.f48859a).k(c0756o.getFilterPredicators());
            this.f1308e.e(c0756o.getFilterPredicators());
        }
        if (c0756o.getSupposeFilterPredicator() != null && (((C0756o) this.f48859a).getSupposeFilterPredicator() == null || !((C0756o) this.f48859a).getSupposeFilterPredicator().equals(c0756o.getSupposeFilterPredicator()))) {
            ((C0756o) this.f48859a).o(c0756o.getSupposeFilterPredicator());
            this.f1309f.e(c0756o.getSupposeFilterPredicator());
        }
        if (c0756o.b() != null && (((C0756o) this.f48859a).b() == null || !((C0756o) this.f48859a).b().equals(c0756o.b()))) {
            ((C0756o) this.f48859a).i(c0756o.b());
            this.f1310g.e(c0756o.b());
        }
        if (((C0756o) this.f48859a).getFilteredSize() != c0756o.getFilteredSize()) {
            ((C0756o) this.f48859a).l(c0756o.getFilteredSize());
            this.f1311h.e(Integer.valueOf(c0756o.getFilteredSize()));
        }
    }
}
