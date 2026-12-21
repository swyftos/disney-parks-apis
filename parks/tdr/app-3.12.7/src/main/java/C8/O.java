package C8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;

/* JADX INFO: compiled from: SmartKeyStatusStateStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class O extends p178n7.a<N> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<p217q7.a> f1199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<p337za.q<? extends List<? extends SmartKeyRealmObject>, ? extends List<? extends SmartKeyRealmObject>>> f1200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<List<? extends SmartKeyRealmObject>> f1201d;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.N, T] */
    public O() {
        this.f48859a = new N();
        this.f1199b = hc.a.B();
        this.f1200c = hc.a.B();
        this.f1201d = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public N a() {
        N n10 = new N();
        n10.g(((N) this.f48859a).getRequestStatus());
        n10.f(((N) this.f48859a).c());
        n10.e(((N) this.f48859a).b());
        return n10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(N n10) {
        if (n10.getRequestStatus() != null && (((N) this.f48859a).getRequestStatus() == null || !((N) this.f48859a).getRequestStatus().equals(n10.getRequestStatus()))) {
            ((N) this.f48859a).g(n10.getRequestStatus());
            this.f1199b.e(n10.getRequestStatus());
        }
        if (((N) this.f48859a).c() == null || !((N) this.f48859a).c().equals(n10.c())) {
            ((N) this.f48859a).f(n10.c());
            this.f1200c.e(n10.c());
        }
        if (n10.b() != null) {
            if (((N) this.f48859a).b() == null || !((N) this.f48859a).b().equals(n10.b())) {
                ((N) this.f48859a).e(n10.b());
                this.f1201d.e(n10.b());
            }
        }
    }
}
