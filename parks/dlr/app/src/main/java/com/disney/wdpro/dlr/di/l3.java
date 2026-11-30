package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class l3 implements tk0.e<com.disney.wdpro.facilityui.maps.provider.a> {
    private final tk0.j<com.disney.wdpro.facilityui.maps.provider.google.a0> fakeMapProvider;
    private final tk0.j<com.disney.wdpro.facilityui.maps.provider.google.t0> googleMapProvider;
    private final a1 module;
    private final tk0.j<com.disney.wdpro.park.settings.u> secretConfigProvider;

    private l3(a1 a1Var, tk0.j<com.disney.wdpro.park.settings.u> jVar, tk0.j<com.disney.wdpro.facilityui.maps.provider.google.t0> jVar2, tk0.j<com.disney.wdpro.facilityui.maps.provider.google.a0> jVar3) {
        this.module = a1Var;
        this.secretConfigProvider = jVar;
        this.googleMapProvider = jVar2;
        this.fakeMapProvider = jVar3;
    }

    public static l3 a(a1 a1Var, tk0.j<com.disney.wdpro.park.settings.u> jVar, tk0.j<com.disney.wdpro.facilityui.maps.provider.google.t0> jVar2, tk0.j<com.disney.wdpro.facilityui.maps.provider.google.a0> jVar3) {
        return new l3(a1Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.facilityui.maps.provider.a c(a1 a1Var, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.facilityui.maps.provider.google.t0 t0Var, com.disney.wdpro.facilityui.maps.provider.google.a0 a0Var) {
        return (com.disney.wdpro.facilityui.maps.provider.a) tk0.i.e(a1Var.m0(uVar, t0Var, a0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.maps.provider.a get() {
        return c(this.module, (com.disney.wdpro.park.settings.u) this.secretConfigProvider.get(), (com.disney.wdpro.facilityui.maps.provider.google.t0) this.googleMapProvider.get(), (com.disney.wdpro.facilityui.maps.provider.google.a0) this.fakeMapProvider.get());
    }
}
