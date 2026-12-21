package C8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject;

/* JADX INFO: compiled from: NewsStateStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class E extends p178n7.a<D> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<p217q7.a> f1158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<List<? extends NewsRealmObject>> f1159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<List<? extends NewsRealmObject>> f1160d;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.D, T] */
    public E() {
        this.f48859a = new D();
        this.f1158b = hc.a.B();
        this.f1159c = hc.a.B();
        this.f1160d = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public D a() {
        D d10 = new D();
        d10.g(((D) this.f48859a).getRequestStatus());
        d10.f(((D) this.f48859a).c());
        d10.e(((D) this.f48859a).b());
        return d10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(D d10) {
        if (d10.getRequestStatus() != null && (((D) this.f48859a).getRequestStatus() == null || !((D) this.f48859a).getRequestStatus().equals(d10.getRequestStatus()))) {
            ((D) this.f48859a).g(d10.getRequestStatus());
            this.f1158b.e(d10.getRequestStatus());
        }
        if (d10.c() != null && (((D) this.f48859a).c() == null || !((D) this.f48859a).c().equals(d10.c()))) {
            ((D) this.f48859a).f(d10.c());
            this.f1159c.e(d10.c());
        }
        if (d10.b() != null) {
            if (((D) this.f48859a).b() == null || !((D) this.f48859a).b().equals(d10.b())) {
                ((D) this.f48859a).e(d10.b());
                this.f1160d.e(d10.b());
            }
        }
    }
}
