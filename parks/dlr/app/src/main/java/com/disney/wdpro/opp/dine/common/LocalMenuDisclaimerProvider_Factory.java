package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class LocalMenuDisclaimerProvider_Factory implements e<LocalMenuDisclaimerProvider> {
    private final j<MobileOrderCopyProvider> copyProvider;

    private LocalMenuDisclaimerProvider_Factory(j<MobileOrderCopyProvider> jVar) {
        this.copyProvider = jVar;
    }

    public static LocalMenuDisclaimerProvider_Factory create(j<MobileOrderCopyProvider> jVar) {
        return new LocalMenuDisclaimerProvider_Factory(jVar);
    }

    public static LocalMenuDisclaimerProvider newInstance(MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new LocalMenuDisclaimerProvider(mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocalMenuDisclaimerProvider m40get() {
        return newInstance((MobileOrderCopyProvider) this.copyProvider.get());
    }
}
