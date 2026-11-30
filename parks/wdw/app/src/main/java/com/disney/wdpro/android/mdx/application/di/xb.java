package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.my_plans_ui.adapter.TruncatedResortDelegateAdapter;

/* JADX INFO: loaded from: classes32.dex */
public final class xb implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final gb module;
    private final jm0.j<TruncatedResortDelegateAdapter> truncatedResortDelegateAdapterProvider;

    private xb(gb gbVar, jm0.j<TruncatedResortDelegateAdapter> jVar) {
        this.module = gbVar;
        this.truncatedResortDelegateAdapterProvider = jVar;
    }

    public static xb a(gb gbVar, jm0.j<TruncatedResortDelegateAdapter> jVar) {
        return new xb(gbVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(gb gbVar, TruncatedResortDelegateAdapter truncatedResortDelegateAdapter) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(gbVar.M(truncatedResortDelegateAdapter));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (TruncatedResortDelegateAdapter) this.truncatedResortDelegateAdapterProvider.get());
    }
}
