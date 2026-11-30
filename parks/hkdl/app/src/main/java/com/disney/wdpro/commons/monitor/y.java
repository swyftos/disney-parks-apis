package com.disney.wdpro.commons.monitor;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class y implements dl0.e<x> {
    private final dl0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final dl0.j<com.google.common.base.m<com.disney.wdpro.commons.settings.d>> configProvider;

    private y(dl0.j<com.google.common.base.m<com.disney.wdpro.commons.settings.d>> jVar, dl0.j<com.disney.wdpro.commons.j> jVar2) {
        this.configProvider = jVar;
        this.commonsEnvironmentProvider = jVar2;
    }

    public static y a(dl0.j<com.google.common.base.m<com.disney.wdpro.commons.settings.d>> jVar, dl0.j<com.disney.wdpro.commons.j> jVar2) {
        return new y(jVar, jVar2);
    }

    public static x c(com.google.common.base.m<com.disney.wdpro.commons.settings.d> mVar, com.disney.wdpro.commons.j jVar) {
        return new x(mVar, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((com.google.common.base.m) this.configProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
    }
}
