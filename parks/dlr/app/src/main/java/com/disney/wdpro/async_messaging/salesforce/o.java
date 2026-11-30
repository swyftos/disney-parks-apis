package com.disney.wdpro.async_messaging.salesforce;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class o implements tk0.e<n> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<nl.a> repositoryProvider;

    private o(tk0.j<Context> jVar, tk0.j<nl.a> jVar2) {
        this.contextProvider = jVar;
        this.repositoryProvider = jVar2;
    }

    public static o a(tk0.j<Context> jVar, tk0.j<nl.a> jVar2) {
        return new o(jVar, jVar2);
    }

    public static n c(Context context, nl.a aVar) {
        return new n(context, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((Context) this.contextProvider.get(), (nl.a) this.repositoryProvider.get());
    }
}
