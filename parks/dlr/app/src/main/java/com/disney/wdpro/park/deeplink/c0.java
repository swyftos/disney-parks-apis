package com.disney.wdpro.park.deeplink;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class c0 implements tk0.e<b0> {
    private final tk0.j<s> deepLinkDispatcherProvider;
    private final tk0.j<v> dynamicDeepLinkProcessorProvider;
    private final tk0.j<a0> interceptorHandlerProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.t> performanceTrackingUtilProvider;

    private c0(tk0.j<s> jVar, tk0.j<com.disney.wdpro.dash.couchbase.t> jVar2, tk0.j<a0> jVar3, tk0.j<v> jVar4) {
        this.deepLinkDispatcherProvider = jVar;
        this.performanceTrackingUtilProvider = jVar2;
        this.interceptorHandlerProvider = jVar3;
        this.dynamicDeepLinkProcessorProvider = jVar4;
    }

    public static c0 a(tk0.j<s> jVar, tk0.j<com.disney.wdpro.dash.couchbase.t> jVar2, tk0.j<a0> jVar3, tk0.j<v> jVar4) {
        return new c0(jVar, jVar2, jVar3, jVar4);
    }

    public static b0 c(s sVar, com.disney.wdpro.dash.couchbase.t tVar, a0 a0Var, v vVar) {
        return new b0(sVar, tVar, a0Var, vVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b0 get() {
        return c((s) this.deepLinkDispatcherProvider.get(), (com.disney.wdpro.dash.couchbase.t) this.performanceTrackingUtilProvider.get(), (a0) this.interceptorHandlerProvider.get(), (v) this.dynamicDeepLinkProcessorProvider.get());
    }
}
