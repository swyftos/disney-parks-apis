package D8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;

/* JADX INFO: compiled from: SmartKeyStatusStateStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class N extends r7.a<M> {
    public final hc.a<u7.a> b;
    public final hc.a<p079za.q<? extends List<? extends SmartKeyRealmObject>, ? extends List<? extends SmartKeyRealmObject>>> c;
    public final hc.a<List<? extends SmartKeyRealmObject>> d;

    public N() {
        ((r7.a) this).a = new M();
        this.b = hc.a.B();
        this.c = hc.a.B();
        this.d = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public M a() {
        M m = new M();
        m.g(((M) ((r7.a) this).a).getRequestStatus());
        m.f(((M) ((r7.a) this).a).c());
        m.e(((M) ((r7.a) this).a).b());
        return m;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(M m) {
        if (m.getRequestStatus() != null && (((M) ((r7.a) this).a).getRequestStatus() == null || !((M) ((r7.a) this).a).getRequestStatus().equals(m.getRequestStatus()))) {
            ((M) ((r7.a) this).a).g(m.getRequestStatus());
            this.b.e(m.getRequestStatus());
        }
        if (((M) ((r7.a) this).a).c() == null || !((M) ((r7.a) this).a).c().equals(m.c())) {
            ((M) ((r7.a) this).a).f(m.c());
            this.c.e(m.c());
        }
        if (m.b() != null) {
            if (((M) ((r7.a) this).a).b() == null || !((M) ((r7.a) this).a).b().equals(m.b())) {
                ((M) ((r7.a) this).a).e(m.b());
                this.d.e(m.b());
            }
        }
    }
}
