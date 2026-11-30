package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ma.orion.ui.deeplink.TripsTabDeepLinkNavigationFactory;

/* JADX INFO: loaded from: classes32.dex */
public final class g4 implements jm0.e<TripsTabDeepLinkNavigationFactory> {
    private final k3 module;
    private final jm0.j<com.disney.wdpro.park.settings.e0> tripsDeepLinkEntryFactoryProvider;

    private g4(k3 k3Var, jm0.j<com.disney.wdpro.park.settings.e0> jVar) {
        this.module = k3Var;
        this.tripsDeepLinkEntryFactoryProvider = jVar;
    }

    public static g4 a(k3 k3Var, jm0.j<com.disney.wdpro.park.settings.e0> jVar) {
        return new g4(k3Var, jVar);
    }

    public static TripsTabDeepLinkNavigationFactory c(k3 k3Var, com.disney.wdpro.park.settings.e0 e0Var) {
        return (TripsTabDeepLinkNavigationFactory) jm0.i.e(k3Var.z(e0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TripsTabDeepLinkNavigationFactory get() {
        return c(this.module, (com.disney.wdpro.park.settings.e0) this.tripsDeepLinkEntryFactoryProvider.get());
    }
}
