package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class ud implements jm0.e<com.disney.wdpro.wayfindingui.manager.b> {
    private final td module;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private ud(td tdVar, jm0.j<com.disney.wdpro.commons.n> jVar) {
        this.module = tdVar;
        this.parkAppConfigurationProvider = jVar;
    }

    public static ud a(td tdVar, jm0.j<com.disney.wdpro.commons.n> jVar) {
        return new ud(tdVar, jVar);
    }

    public static com.disney.wdpro.wayfindingui.manager.b c(td tdVar, com.disney.wdpro.commons.n nVar) {
        return (com.disney.wdpro.wayfindingui.manager.b) jm0.i.e(tdVar.a(nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.wayfindingui.manager.b get() {
        return c(this.module, (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
