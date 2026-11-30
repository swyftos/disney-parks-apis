package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class r4 implements jm0.e<com.disney.wdpro.facilityui.maps.provider.a> {
    private final jm0.j<com.disney.wdpro.facilityui.maps.provider.google.a0> fakeMapProvider;
    private final jm0.j<com.disney.wdpro.facilityui.maps.provider.google.t0> googleMapProvider;
    private final k3 module;
    private final jm0.j<com.disney.wdpro.park.settings.u> secretConfigProvider;

    private r4(k3 k3Var, jm0.j<com.disney.wdpro.park.settings.u> jVar, jm0.j<com.disney.wdpro.facilityui.maps.provider.google.t0> jVar2, jm0.j<com.disney.wdpro.facilityui.maps.provider.google.a0> jVar3) {
        this.module = k3Var;
        this.secretConfigProvider = jVar;
        this.googleMapProvider = jVar2;
        this.fakeMapProvider = jVar3;
    }

    public static r4 a(k3 k3Var, jm0.j<com.disney.wdpro.park.settings.u> jVar, jm0.j<com.disney.wdpro.facilityui.maps.provider.google.t0> jVar2, jm0.j<com.disney.wdpro.facilityui.maps.provider.google.a0> jVar3) {
        return new r4(k3Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.facilityui.maps.provider.a c(k3 k3Var, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.facilityui.maps.provider.google.t0 t0Var, com.disney.wdpro.facilityui.maps.provider.google.a0 a0Var) {
        return (com.disney.wdpro.facilityui.maps.provider.a) jm0.i.e(k3Var.K(uVar, t0Var, a0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.maps.provider.a get() {
        return c(this.module, (com.disney.wdpro.park.settings.u) this.secretConfigProvider.get(), (com.disney.wdpro.facilityui.maps.provider.google.t0) this.googleMapProvider.get(), (com.disney.wdpro.facilityui.maps.provider.google.a0) this.fakeMapProvider.get());
    }
}
