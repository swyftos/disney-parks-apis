package com.disney.wdpro.dash.util;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements tk0.e<d> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;

    private e(tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static e a(tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar) {
        return new e(jVar);
    }

    public static d c(com.disney.wdpro.httpclient.authentication.f fVar) {
        return new d(fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
