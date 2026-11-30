package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g6 implements dl0.e<jw.f> {
    private final dl0.j<com.disney.wdpro.commons.settings.b> appSettingsProvider;
    private final a6 module;

    private g6(a6 a6Var, dl0.j<com.disney.wdpro.commons.settings.b> jVar) {
        this.module = a6Var;
        this.appSettingsProvider = jVar;
    }

    public static g6 a(a6 a6Var, dl0.j<com.disney.wdpro.commons.settings.b> jVar) {
        return new g6(a6Var, jVar);
    }

    public static jw.f c(a6 a6Var, com.disney.wdpro.commons.settings.b bVar) {
        return (jw.f) dl0.i.e(a6Var.f(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public jw.f get() {
        return c(this.module, (com.disney.wdpro.commons.settings.b) this.appSettingsProvider.get());
    }
}
