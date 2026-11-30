package com.disney.wdpro.facilityui.fragments.detail.config;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class o1 implements jm0.e<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0> {
    private final jm0.j<Context> contextProvider;
    private final m module;

    private o1(m mVar, jm0.j<Context> jVar) {
        this.module = mVar;
        this.contextProvider = jVar;
    }

    public static o1 a(m mVar, jm0.j<Context> jVar) {
        return new o1(mVar, jVar);
    }

    public static com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0 c(m mVar, Context context) {
        return (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0) jm0.i.e(mVar.b0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0 get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
