package com.disney.wdpro.dlr.di;

import com.disney.wdpro.park.model.AnalyticsConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class d1 implements tk0.e<AnalyticsConfiguration> {
    private final a1 module;
    private final tk0.j<com.disney.wdpro.commons.settings.b> settingsProvider;

    private d1(a1 a1Var, tk0.j<com.disney.wdpro.commons.settings.b> jVar) {
        this.module = a1Var;
        this.settingsProvider = jVar;
    }

    public static d1 a(a1 a1Var, tk0.j<com.disney.wdpro.commons.settings.b> jVar) {
        return new d1(a1Var, jVar);
    }

    public static AnalyticsConfiguration c(a1 a1Var, com.disney.wdpro.commons.settings.b bVar) {
        return (AnalyticsConfiguration) tk0.i.e(a1Var.e(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AnalyticsConfiguration get() {
        return c(this.module, (com.disney.wdpro.commons.settings.b) this.settingsProvider.get());
    }
}
