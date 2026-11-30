package com.disney.wdpro.dash.dash_secure;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g0 implements tk0.e<f0> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<a> dashSecureApiClientProvider;

    private g0(tk0.j<a> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2) {
        this.dashSecureApiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static g0 a(tk0.j<a> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2) {
        return new g0(jVar, jVar2);
    }

    public static f0 c(a aVar, com.disney.wdpro.httpclient.authentication.f fVar) {
        return new f0(aVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f0 get() {
        return c((a) this.dashSecureApiClientProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
