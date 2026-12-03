package D8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassCancelScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0306h extends r7.a<C0305g> {
    public final hc.a<RequestStatus> b;
    public final hc.a<List<? extends FastPassStandardEntitlementV2>> c;
    public final hc.a<List<? extends FastPassStandardEntitlementV2>> d;
    public final hc.a<List<String>> e;
    public final hc.a<B8.a<C0305g>> f;

    public C0306h() {
        ((r7.a) this).a = new C0305g();
        this.b = hc.a.B();
        this.c = hc.a.B();
        this.d = hc.a.B();
        this.e = hc.a.B();
        this.f = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0305g a() {
        C0305g c0305g = new C0305g();
        c0305g.a(((C0305g) ((r7.a) this).a).getRequestStatus());
        c0305g.j(((C0305g) ((r7.a) this).a).f());
        c0305g.i(((C0305g) ((r7.a) this).a).e());
        c0305g.h(((C0305g) ((r7.a) this).a).c());
        c0305g.g(((C0305g) ((r7.a) this).a).b());
        return c0305g;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(C0305g c0305g) {
        if (c0305g.getRequestStatus() != null && (((C0305g) ((r7.a) this).a).getRequestStatus() == null || !((C0305g) ((r7.a) this).a).getRequestStatus().equals(c0305g.getRequestStatus()))) {
            ((C0305g) ((r7.a) this).a).a(c0305g.getRequestStatus());
            this.b.e(c0305g.getRequestStatus());
        }
        if (c0305g.f() != null && (((C0305g) ((r7.a) this).a).f() == null || !((C0305g) ((r7.a) this).a).f().equals(c0305g.f()))) {
            ((C0305g) ((r7.a) this).a).j(c0305g.f());
            this.c.e(c0305g.f());
        }
        if (c0305g.e() != null && (((C0305g) ((r7.a) this).a).e() == null || !((C0305g) ((r7.a) this).a).e().equals(c0305g.e()))) {
            ((C0305g) ((r7.a) this).a).i(c0305g.e());
            this.d.e(c0305g.e());
        }
        if (c0305g.c() != null && (((C0305g) ((r7.a) this).a).c() == null || !((C0305g) ((r7.a) this).a).c().equals(c0305g.c()))) {
            ((C0305g) ((r7.a) this).a).h(c0305g.c());
            this.e.e(c0305g.c());
        }
        if (((C0305g) ((r7.a) this).a).b() == null || !((C0305g) ((r7.a) this).a).b().equals(c0305g.b())) {
            ((C0305g) ((r7.a) this).a).g(c0305g.b());
            this.f.e(c0305g.b());
        }
    }
}
