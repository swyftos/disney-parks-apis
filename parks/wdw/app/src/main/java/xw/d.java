package xw;

import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements jm0.e<bt.c> {
    private final j<fv.d> manageReporterProvider;
    private final a module;

    private d(a aVar, j<fv.d> jVar) {
        this.module = aVar;
        this.manageReporterProvider = jVar;
    }

    public static d a(a aVar, j<fv.d> jVar) {
        return new d(aVar, jVar);
    }

    public static bt.c c(a aVar, fv.d dVar) {
        return (bt.c) i.e(aVar.c(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bt.c get() {
        return c(this.module, (fv.d) this.manageReporterProvider.get());
    }
}
