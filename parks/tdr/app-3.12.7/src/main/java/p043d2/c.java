package p043d2;

import androidx.p013lifecycle.t;
import p030c2.o;

/* JADX INFO: compiled from: OperationImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c implements o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t<o.b> f32692c = new t<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.work.impl.utils.futures.c<o.b.c> f32693d = androidx.work.impl.utils.futures.c.u();

    public c() {
        a(o.f23131b);
    }

    public void a(o.b bVar) {
        this.f32692c.m(bVar);
        if (bVar instanceof o.b.c) {
            this.f32693d.q((o.b.c) bVar);
        } else if (bVar instanceof o.b.a) {
            this.f32693d.r(((o.b.a) bVar).a());
        }
    }
}
