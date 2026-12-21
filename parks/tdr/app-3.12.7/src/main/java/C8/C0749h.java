package C8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassCancelScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C0749h extends p178n7.a<C0748g> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<RequestStatus> f1261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<List<? extends FastPassStandardEntitlementV2>> f1262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<List<? extends FastPassStandardEntitlementV2>> f1263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hc.a<List<String>> f1264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hc.a<A8.a<C0748g>> f1265f;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.g, T] */
    public C0749h() {
        this.f48859a = new C0748g();
        this.f1261b = hc.a.B();
        this.f1262c = hc.a.B();
        this.f1263d = hc.a.B();
        this.f1264e = hc.a.B();
        this.f1265f = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0748g a() {
        C0748g c0748g = new C0748g();
        c0748g.a(((C0748g) this.f48859a).getRequestStatus());
        c0748g.j(((C0748g) this.f48859a).f());
        c0748g.i(((C0748g) this.f48859a).e());
        c0748g.h(((C0748g) this.f48859a).c());
        c0748g.g(((C0748g) this.f48859a).b());
        return c0748g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(C0748g c0748g) {
        if (c0748g.getRequestStatus() != null && (((C0748g) this.f48859a).getRequestStatus() == null || !((C0748g) this.f48859a).getRequestStatus().equals(c0748g.getRequestStatus()))) {
            ((C0748g) this.f48859a).a(c0748g.getRequestStatus());
            this.f1261b.e(c0748g.getRequestStatus());
        }
        if (c0748g.f() != null && (((C0748g) this.f48859a).f() == null || !((C0748g) this.f48859a).f().equals(c0748g.f()))) {
            ((C0748g) this.f48859a).j(c0748g.f());
            this.f1262c.e(c0748g.f());
        }
        if (c0748g.e() != null && (((C0748g) this.f48859a).e() == null || !((C0748g) this.f48859a).e().equals(c0748g.e()))) {
            ((C0748g) this.f48859a).i(c0748g.e());
            this.f1263d.e(c0748g.e());
        }
        if (c0748g.c() != null && (((C0748g) this.f48859a).c() == null || !((C0748g) this.f48859a).c().equals(c0748g.c()))) {
            ((C0748g) this.f48859a).h(c0748g.c());
            this.f1264e.e(c0748g.c());
        }
        if (((C0748g) this.f48859a).b() == null || !((C0748g) this.f48859a).b().equals(c0748g.b())) {
            ((C0748g) this.f48859a).g(c0748g.b());
            this.f1265f.e(c0748g.b());
        }
    }
}
