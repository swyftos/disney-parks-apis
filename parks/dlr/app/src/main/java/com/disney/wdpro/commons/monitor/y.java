package com.disney.wdpro.commons.monitor;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class y implements tk0.e<x> {
    private final tk0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final tk0.j<com.google.common.base.p<com.disney.wdpro.commons.settings.d>> configProvider;

    private y(tk0.j<com.google.common.base.p<com.disney.wdpro.commons.settings.d>> jVar, tk0.j<com.disney.wdpro.commons.j> jVar2) {
        this.configProvider = jVar;
        this.commonsEnvironmentProvider = jVar2;
    }

    public static y a(tk0.j<com.google.common.base.p<com.disney.wdpro.commons.settings.d>> jVar, tk0.j<com.disney.wdpro.commons.j> jVar2) {
        return new y(jVar, jVar2);
    }

    public static x c(com.google.common.base.p<com.disney.wdpro.commons.settings.d> pVar, com.disney.wdpro.commons.j jVar) {
        return new x(pVar, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((com.google.common.base.p) this.configProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
    }
}
