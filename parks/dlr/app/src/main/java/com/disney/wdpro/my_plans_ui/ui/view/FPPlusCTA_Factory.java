package com.disney.wdpro.my_plans_ui.ui.view;

import com.disney.wdpro.analytics.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class FPPlusCTA_Factory implements tk0.e<FPPlusCTA> {
    private final j<k> analyticsHelperProvider;
    private final j<FPPlusCTA.FPPlusCTANavigationEntry> fpPlusCTANavigationEntryProvider;

    private FPPlusCTA_Factory(j<FPPlusCTA.FPPlusCTANavigationEntry> jVar, j<k> jVar2) {
        this.fpPlusCTANavigationEntryProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static FPPlusCTA_Factory create(j<FPPlusCTA.FPPlusCTANavigationEntry> jVar, j<k> jVar2) {
        return new FPPlusCTA_Factory(jVar, jVar2);
    }

    public static FPPlusCTA newInstance(FPPlusCTA.FPPlusCTANavigationEntry fPPlusCTANavigationEntry, k kVar) {
        return new FPPlusCTA(fPPlusCTANavigationEntry, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FPPlusCTA m278get() {
        return newInstance((FPPlusCTA.FPPlusCTANavigationEntry) this.fpPlusCTANavigationEntryProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
