package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.park.model.AnalyticsConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class n0 implements jm0.e<AnalyticsConfiguration> {
    private final m0 module;
    private final jm0.j<com.disney.wdpro.commons.settings.b> settingsProvider;

    private n0(m0 m0Var, jm0.j<com.disney.wdpro.commons.settings.b> jVar) {
        this.module = m0Var;
        this.settingsProvider = jVar;
    }

    public static n0 a(m0 m0Var, jm0.j<com.disney.wdpro.commons.settings.b> jVar) {
        return new n0(m0Var, jVar);
    }

    public static AnalyticsConfiguration c(m0 m0Var, com.disney.wdpro.commons.settings.b bVar) {
        return (AnalyticsConfiguration) jm0.i.e(m0Var.e(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AnalyticsConfiguration get() {
        return c(this.module, (com.disney.wdpro.commons.settings.b) this.settingsProvider.get());
    }
}
