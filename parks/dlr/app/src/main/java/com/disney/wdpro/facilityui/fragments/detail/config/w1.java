package com.disney.wdpro.facilityui.fragments.detail.config;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class w1 implements tk0.e<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0> {
    private final tk0.j<Context> contextProvider;
    private final o module;

    private w1(o oVar, tk0.j<Context> jVar) {
        this.module = oVar;
        this.contextProvider = jVar;
    }

    public static w1 a(o oVar, tk0.j<Context> jVar) {
        return new w1(oVar, jVar);
    }

    public static com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0 c(o oVar, Context context) {
        return (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0) tk0.i.e(oVar.h0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0 get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
