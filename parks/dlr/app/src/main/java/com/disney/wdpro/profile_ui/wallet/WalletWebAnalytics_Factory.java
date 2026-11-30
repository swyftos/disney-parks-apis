package com.disney.wdpro.profile_ui.wallet;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class WalletWebAnalytics_Factory implements e<WalletWebAnalytics> {
    private final j<k> analyticsHelperProvider;

    private WalletWebAnalytics_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static WalletWebAnalytics_Factory create(j<k> jVar) {
        return new WalletWebAnalytics_Factory(jVar);
    }

    public static WalletWebAnalytics newInstance(k kVar) {
        return new WalletWebAnalytics(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalletWebAnalytics m561get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
