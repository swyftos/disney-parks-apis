package jl;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class t implements tk0.e<com.disney.wdpro.async_messaging.analytics.d> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final l module;

    private t(l lVar, tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<Context> jVar2) {
        this.module = lVar;
        this.analyticsHelperProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static t a(l lVar, tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<Context> jVar2) {
        return new t(lVar, jVar, jVar2);
    }

    public static com.disney.wdpro.async_messaging.analytics.d c(l lVar, com.disney.wdpro.analytics.k kVar, Context context) {
        return (com.disney.wdpro.async_messaging.analytics.d) tk0.i.e(lVar.h(kVar, context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.async_messaging.analytics.d get() {
        return c(this.module, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get());
    }
}
