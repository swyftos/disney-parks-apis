package s70;

import dl0.e;
import dl0.i;
import dl0.j;
import fp.k;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class l0 implements e<k> {
    private final j<e0.b> holderProvider;
    private final e0 module;

    private l0(e0 e0Var, j<e0.b> jVar) {
        this.module = e0Var;
        this.holderProvider = jVar;
    }

    public static l0 a(e0 e0Var, j<e0.b> jVar) {
        return new l0(e0Var, jVar);
    }

    public static k c(e0 e0Var, e0.b bVar) {
        return (k) i.e(e0Var.d(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c(this.module, (e0.b) this.holderProvider.get());
    }
}
