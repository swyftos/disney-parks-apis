package xv;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h6 implements dl0.e<jw.j> {
    private final dl0.j<Context> contextProvider;
    private final a6 module;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private h6(a6 a6Var, dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.n> jVar2) {
        this.module = a6Var;
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static h6 a(a6 a6Var, dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.n> jVar2) {
        return new h6(a6Var, jVar, jVar2);
    }

    public static jw.j c(a6 a6Var, Context context, com.disney.wdpro.commons.n nVar) {
        return (jw.j) dl0.i.e(a6Var.g(context, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public jw.j get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
