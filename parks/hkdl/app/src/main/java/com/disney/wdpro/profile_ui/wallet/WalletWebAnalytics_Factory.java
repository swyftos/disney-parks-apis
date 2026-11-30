package com.disney.wdpro.profile_ui.wallet;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class WalletWebAnalytics_Factory implements e<WalletWebAnalytics> {
    private final j<qm.j> analyticsHelperProvider;

    private WalletWebAnalytics_Factory(j<qm.j> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static WalletWebAnalytics_Factory create(j<qm.j> jVar) {
        return new WalletWebAnalytics_Factory(jVar);
    }

    public static WalletWebAnalytics newInstance(qm.j jVar) {
        return new WalletWebAnalytics(jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalletWebAnalytics m75get() {
        return newInstance((qm.j) this.analyticsHelperProvider.get());
    }
}
