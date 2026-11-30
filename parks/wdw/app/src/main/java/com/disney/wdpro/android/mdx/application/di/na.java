package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.virtualqueue.service.model.VirtualQueueEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class na implements jm0.e<VirtualQueueEnvironment> {
    private final la module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private na(la laVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = laVar;
        this.wdwEnvironmentProvider = jVar;
    }

    public static na a(la laVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new na(laVar, jVar);
    }

    public static VirtualQueueEnvironment c(la laVar, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (VirtualQueueEnvironment) jm0.i.e(laVar.b(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public VirtualQueueEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
