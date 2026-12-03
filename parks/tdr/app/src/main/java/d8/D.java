package D8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject;

/* JADX INFO: compiled from: NewsStateStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class D extends r7.a<C> {
    public final hc.a<u7.a> b;
    public final hc.a<List<? extends NewsRealmObject>> c;
    public final hc.a<List<? extends NewsRealmObject>> d;

    public D() {
        ((r7.a) this).a = new C();
        this.b = hc.a.B();
        this.c = hc.a.B();
        this.d = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C a() {
        C c = new C();
        c.g(((C) ((r7.a) this).a).getRequestStatus());
        c.f(((C) ((r7.a) this).a).c());
        c.e(((C) ((r7.a) this).a).b());
        return c;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(C c) {
        if (c.getRequestStatus() != null && (((C) ((r7.a) this).a).getRequestStatus() == null || !((C) ((r7.a) this).a).getRequestStatus().equals(c.getRequestStatus()))) {
            ((C) ((r7.a) this).a).g(c.getRequestStatus());
            this.b.e(c.getRequestStatus());
        }
        if (c.c() != null && (((C) ((r7.a) this).a).c() == null || !((C) ((r7.a) this).a).c().equals(c.c()))) {
            ((C) ((r7.a) this).a).f(c.c());
            this.c.e(c.c());
        }
        if (c.b() != null) {
            if (((C) ((r7.a) this).a).b() == null || !((C) ((r7.a) this).a).b().equals(c.b())) {
                ((C) ((r7.a) this).a).e(c.b());
                this.d.e(c.b());
            }
        }
    }
}
