package com.disney.wdpro.park.tutorial;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class q implements tk0.e<p> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.park.finder.b> finderConfigProvider;

    private q(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.park.finder.b> jVar2) {
        this.contextProvider = jVar;
        this.finderConfigProvider = jVar2;
    }

    public static q a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.park.finder.b> jVar2) {
        return new q(jVar, jVar2);
    }

    public static p c(Context context, com.disney.wdpro.park.finder.b bVar) {
        return new p(context, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.park.finder.b) this.finderConfigProvider.get());
    }
}
