package com.disney.wdpro.facilityui.fragments.detail.config;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class n1 implements jm0.e<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k0> {
    private final jm0.j<Context> contextProvider;
    private final m module;

    private n1(m mVar, jm0.j<Context> jVar) {
        this.module = mVar;
        this.contextProvider = jVar;
    }

    public static n1 a(m mVar, jm0.j<Context> jVar) {
        return new n1(mVar, jVar);
    }

    public static com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k0 c(m mVar, Context context) {
        return (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k0) jm0.i.e(mVar.a0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.k0 get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
