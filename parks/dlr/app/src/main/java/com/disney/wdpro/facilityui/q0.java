package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class q0 implements tk0.e<com.disney.wdpro.facilityui.fragments.detail.config.z1> {
    private final tk0.j<com.disney.wdpro.facilityui.fragments.detail.config.f> defaultFinderDetailConfigurationProvider;
    private final d module;

    private q0(d dVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.config.f> jVar) {
        this.module = dVar;
        this.defaultFinderDetailConfigurationProvider = jVar;
    }

    public static q0 a(d dVar, tk0.j<com.disney.wdpro.facilityui.fragments.detail.config.f> jVar) {
        return new q0(dVar, jVar);
    }

    public static com.disney.wdpro.facilityui.fragments.detail.config.z1 c(d dVar, com.disney.wdpro.facilityui.fragments.detail.config.f fVar) {
        return (com.disney.wdpro.facilityui.fragments.detail.config.z1) tk0.i.e(dVar.N(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.fragments.detail.config.z1 get() {
        return c(this.module, (com.disney.wdpro.facilityui.fragments.detail.config.f) this.defaultFinderDetailConfigurationProvider.get());
    }
}
