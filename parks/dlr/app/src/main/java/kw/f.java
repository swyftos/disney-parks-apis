package kw;

import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements tk0.e<os.e> {
    private final a module;
    private final j<su.d> reporterProvider;

    private f(a aVar, j<su.d> jVar) {
        this.module = aVar;
        this.reporterProvider = jVar;
    }

    public static f a(a aVar, j<su.d> jVar) {
        return new f(aVar, jVar);
    }

    public static os.e c(a aVar, su.d dVar) {
        return (os.e) i.e(aVar.e(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public os.e get() {
        return c(this.module, (su.d) this.reporterProvider.get());
    }
}
