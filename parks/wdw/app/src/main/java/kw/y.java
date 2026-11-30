package kw;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements jm0.e<us.a> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final x module;

    private y(x xVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2) {
        this.module = xVar;
        this.contextProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static y a(x xVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2) {
        return new y(xVar, jVar, jVar2);
    }

    public static us.a c(x xVar, Context context, com.disney.wdpro.analytics.o oVar) {
        return (us.a) jm0.i.e(xVar.a(context, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public us.a get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
