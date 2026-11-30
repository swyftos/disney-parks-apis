package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class q6 implements dl0.e<com.disney.wdpro.commons.settings.d> {
    private final dl0.j<jw.j> hkdlSecretConfigProvider;
    private final a6 module;

    private q6(a6 a6Var, dl0.j<jw.j> jVar) {
        this.module = a6Var;
        this.hkdlSecretConfigProvider = jVar;
    }

    public static q6 a(a6 a6Var, dl0.j<jw.j> jVar) {
        return new q6(a6Var, jVar);
    }

    public static com.disney.wdpro.commons.settings.d c(a6 a6Var, jw.j jVar) {
        return (com.disney.wdpro.commons.settings.d) dl0.i.e(a6Var.p(jVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.settings.d get() {
        return c(this.module, (jw.j) this.hkdlSecretConfigProvider.get());
    }
}
