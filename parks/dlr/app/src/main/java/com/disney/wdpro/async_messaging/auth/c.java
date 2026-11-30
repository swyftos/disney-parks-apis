package com.disney.wdpro.async_messaging.auth;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class c implements tk0.e<b> {
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;

    private c(j<com.disney.wdpro.httpclient.authentication.f> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static c a(j<com.disney.wdpro.httpclient.authentication.f> jVar) {
        return new c(jVar);
    }

    public static b c(com.disney.wdpro.httpclient.authentication.f fVar) {
        return new b(fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
