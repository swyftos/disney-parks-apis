package xw;

import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements jm0.e<bt.a> {
    private final a module;
    private final j<fv.d> reporterProvider;

    private c(a aVar, j<fv.d> jVar) {
        this.module = aVar;
        this.reporterProvider = jVar;
    }

    public static c a(a aVar, j<fv.d> jVar) {
        return new c(aVar, jVar);
    }

    public static bt.a c(a aVar, fv.d dVar) {
        return (bt.a) i.e(aVar.b(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bt.a get() {
        return c(this.module, (fv.d) this.reporterProvider.get());
    }
}
