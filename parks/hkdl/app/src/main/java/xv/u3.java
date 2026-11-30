package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class u3 implements dl0.e<com.disney.wdpro.commons.i> {
    private final dl0.j<jw.c> configProvider;
    private final c2 module;

    private u3(c2 c2Var, dl0.j<jw.c> jVar) {
        this.module = c2Var;
        this.configProvider = jVar;
    }

    public static u3 a(c2 c2Var, dl0.j<jw.c> jVar) {
        return new u3(c2Var, jVar);
    }

    public static com.disney.wdpro.commons.i c(c2 c2Var, jw.c cVar) {
        return (com.disney.wdpro.commons.i) dl0.i.e(c2Var.R(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.i get() {
        return c(this.module, (jw.c) this.configProvider.get());
    }
}
