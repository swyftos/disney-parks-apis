package p024e2;

import androidx.p005lifecycle.t;
import p019d2.o;

/* JADX INFO: compiled from: OperationImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c implements o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t<o.b> f17185c = new t<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.work.impl.utils.futures.c<o.b.c> f17186d = androidx.work.impl.utils.futures.c.u();

    public c() {
        a(o.f16919b);
    }

    public void a(o.b bVar) {
        this.f17185c.m(bVar);
        if (bVar instanceof o.b.c) {
            this.f17186d.q((o.b.c) bVar);
        } else if (bVar instanceof o.b.a) {
            this.f17186d.r(((o.b.a) bVar).a());
        }
    }
}
