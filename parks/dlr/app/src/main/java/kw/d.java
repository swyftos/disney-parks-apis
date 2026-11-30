package kw;

import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements tk0.e<os.c> {
    private final j<su.d> manageReporterProvider;
    private final a module;

    private d(a aVar, j<su.d> jVar) {
        this.module = aVar;
        this.manageReporterProvider = jVar;
    }

    public static d a(a aVar, j<su.d> jVar) {
        return new d(aVar, jVar);
    }

    public static os.c c(a aVar, su.d dVar) {
        return (os.c) i.e(aVar.c(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public os.c get() {
        return c(this.module, (su.d) this.manageReporterProvider.get());
    }
}
