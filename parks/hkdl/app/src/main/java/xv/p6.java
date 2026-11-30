package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class p6 implements dl0.e<com.disney.wdpro.commons.settings.c> {
    private final dl0.j<jw.j> hkdlSecretConfigProvider;
    private final a6 module;

    private p6(a6 a6Var, dl0.j<jw.j> jVar) {
        this.module = a6Var;
        this.hkdlSecretConfigProvider = jVar;
    }

    public static p6 a(a6 a6Var, dl0.j<jw.j> jVar) {
        return new p6(a6Var, jVar);
    }

    public static com.disney.wdpro.commons.settings.c c(a6 a6Var, jw.j jVar) {
        return (com.disney.wdpro.commons.settings.c) dl0.i.e(a6Var.o(jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.settings.c get() {
        return c(this.module, (jw.j) this.hkdlSecretConfigProvider.get());
    }
}
