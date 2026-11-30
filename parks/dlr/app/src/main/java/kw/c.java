package kw;

import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements tk0.e<os.a> {
    private final a module;
    private final j<su.d> reporterProvider;

    private c(a aVar, j<su.d> jVar) {
        this.module = aVar;
        this.reporterProvider = jVar;
    }

    public static c a(a aVar, j<su.d> jVar) {
        return new c(aVar, jVar);
    }

    public static os.a c(a aVar, su.d dVar) {
        return (os.a) i.e(aVar.b(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public os.a get() {
        return c(this.module, (su.d) this.reporterProvider.get());
    }
}
