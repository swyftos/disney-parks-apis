package xw;

import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<bt.f> {
    private final a module;
    private final j<fv.d> reporterProvider;

    private f(a aVar, j<fv.d> jVar) {
        this.module = aVar;
        this.reporterProvider = jVar;
    }

    public static f a(a aVar, j<fv.d> jVar) {
        return new f(aVar, jVar);
    }

    public static bt.f c(a aVar, fv.d dVar) {
        return (bt.f) i.e(aVar.e(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bt.f get() {
        return c(this.module, (fv.d) this.reporterProvider.get());
    }
}
