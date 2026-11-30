package com.disney.wdpro.park.adobe;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class v implements tk0.e<u> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;

    private v(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2) {
        this.contextProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static v a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2) {
        return new v(jVar, jVar2);
    }

    public static u c(Context context, com.disney.wdpro.httpclient.authentication.f fVar) {
        return new u(context, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
