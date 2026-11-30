package fl;

import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class h implements dl0.e<g> {
    private final j<cl.c> a;

    private h(j<cl.c> jVar) {
        this.a = jVar;
    }

    public static h a(j<cl.c> jVar) {
        return new h(jVar);
    }

    public static g c(cl.c cVar) {
        return new g(cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((cl.c) this.a.get());
    }
}
