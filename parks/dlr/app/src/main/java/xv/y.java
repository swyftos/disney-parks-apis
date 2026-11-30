package xv;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class y implements tk0.e<gs.a> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final x module;

    private y(x xVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2) {
        this.module = xVar;
        this.contextProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static y a(x xVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2) {
        return new y(xVar, jVar, jVar2);
    }

    public static gs.a c(x xVar, Context context, com.disney.wdpro.analytics.o oVar) {
        return (gs.a) tk0.i.e(xVar.a(context, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public gs.a get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
