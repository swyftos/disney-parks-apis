package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.navigation;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class GeniePlusV2PaymentsUniversalCheckoutNavigatorImpl_Factory implements e<GeniePlusV2PaymentsUniversalCheckoutNavigatorImpl> {
    private final j<a> appVersionUtilsProvider;
    private final j<c> navigatorProvider;
    private final j<RemoteConfiguration> remoteConfigProvider;

    private GeniePlusV2PaymentsUniversalCheckoutNavigatorImpl_Factory(j<c> jVar, j<RemoteConfiguration> jVar2, j<a> jVar3) {
        this.navigatorProvider = jVar;
        this.remoteConfigProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static GeniePlusV2PaymentsUniversalCheckoutNavigatorImpl_Factory create(j<c> jVar, j<RemoteConfiguration> jVar2, j<a> jVar3) {
        return new GeniePlusV2PaymentsUniversalCheckoutNavigatorImpl_Factory(jVar, jVar2, jVar3);
    }

    public static GeniePlusV2PaymentsUniversalCheckoutNavigatorImpl newInstance(c cVar, RemoteConfiguration remoteConfiguration, a aVar) {
        return new GeniePlusV2PaymentsUniversalCheckoutNavigatorImpl(cVar, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeniePlusV2PaymentsUniversalCheckoutNavigatorImpl m878get() {
        return newInstance((c) this.navigatorProvider.get(), (RemoteConfiguration) this.remoteConfigProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}
