package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j3 implements dl0.e<com.disney.wdpro.commons.k> {
    private final dl0.j<jw.c> configProvider;
    private final c2 module;

    private j3(c2 c2Var, dl0.j<jw.c> jVar) {
        this.module = c2Var;
        this.configProvider = jVar;
    }

    public static j3 a(c2 c2Var, dl0.j<jw.c> jVar) {
        return new j3(c2Var, jVar);
    }

    public static com.disney.wdpro.commons.k c(c2 c2Var, jw.c cVar) {
        return (com.disney.wdpro.commons.k) dl0.i.e(c2Var.G(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.k get() {
        return c(this.module, (jw.c) this.configProvider.get());
    }
}
