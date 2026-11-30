package com.disney.wdpro.dlr.di;

import com.disney.wdpro.ma.orion.ui.deeplink.TripsTabDeepLinkNavigationFactory;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class y2 implements tk0.e<TripsTabDeepLinkNavigationFactory> {
    private final a1 module;
    private final tk0.j<com.disney.wdpro.park.settings.d0> tripsDeepLinkEntryFactoryProvider;

    private y2(a1 a1Var, tk0.j<com.disney.wdpro.park.settings.d0> jVar) {
        this.module = a1Var;
        this.tripsDeepLinkEntryFactoryProvider = jVar;
    }

    public static y2 a(a1 a1Var, tk0.j<com.disney.wdpro.park.settings.d0> jVar) {
        return new y2(a1Var, jVar);
    }

    public static TripsTabDeepLinkNavigationFactory c(a1 a1Var, com.disney.wdpro.park.settings.d0 d0Var) {
        return (TripsTabDeepLinkNavigationFactory) tk0.i.e(a1Var.Z(d0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TripsTabDeepLinkNavigationFactory get() {
        return c(this.module, (com.disney.wdpro.park.settings.d0) this.tripsDeepLinkEntryFactoryProvider.get());
    }
}
