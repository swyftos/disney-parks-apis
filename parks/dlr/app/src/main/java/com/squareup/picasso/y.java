package com.squareup.picasso;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y implements tk0.e<w> {
    private final tk0.j<Context> a;
    private final tk0.j<com.disney.wdpro.park.monitor.j> b;

    private y(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.park.monitor.j> jVar2) {
        this.a = jVar;
        this.b = jVar2;
    }

    public static y a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.park.monitor.j> jVar2) {
        return new y(jVar, jVar2);
    }

    public static w c(Context context, com.disney.wdpro.park.monitor.j jVar) {
        return new w(context, jVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w get() {
        return c(this.a.get(), this.b.get());
    }
}
