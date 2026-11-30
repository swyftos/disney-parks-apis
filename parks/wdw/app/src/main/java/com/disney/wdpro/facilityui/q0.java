package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 implements jm0.e<com.disney.wdpro.facilityui.fragments.detail.config.x1> {
    private final jm0.j<com.disney.wdpro.facilityui.fragments.detail.config.e> defaultFinderDetailConfigurationProvider;
    private final d module;

    private q0(d dVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.config.e> jVar) {
        this.module = dVar;
        this.defaultFinderDetailConfigurationProvider = jVar;
    }

    public static q0 a(d dVar, jm0.j<com.disney.wdpro.facilityui.fragments.detail.config.e> jVar) {
        return new q0(dVar, jVar);
    }

    public static com.disney.wdpro.facilityui.fragments.detail.config.x1 c(d dVar, com.disney.wdpro.facilityui.fragments.detail.config.e eVar) {
        return (com.disney.wdpro.facilityui.fragments.detail.config.x1) jm0.i.e(dVar.N(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.detail.config.x1 get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.config.e) this.defaultFinderDetailConfigurationProvider.get());
    }
}
