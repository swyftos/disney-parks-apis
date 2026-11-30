package com.disney.wdpro.facilityui.fragments.detail.config;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0> activityTypeAdapterProvider;
    private final m module;

    private o(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0> jVar) {
        this.module = mVar;
        this.activityTypeAdapterProvider = jVar;
    }

    public static o a(m mVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0> jVar) {
        return new o(mVar, jVar);
    }

    public static com.disney.wdpro.commons.adapter.c c(m mVar, com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0 j0Var) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(mVar.b(j0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0) this.activityTypeAdapterProvider.get());
    }
}
