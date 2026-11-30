package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.navigation.GeniePlusV2PaymentsUniversalCheckoutNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2ReviewDetailModule_ProvideUniversalCheckoutNavigator$orion_ui_releaseFactory implements e<GeniePlusV2PaymentsUniversalCheckoutNavigator> {
    private final j<a> appVersionUtilsProvider;
    private final OrionGeniePlusV2ReviewDetailModule module;
    private final j<RemoteConfiguration> remoteConfigProvider;

    private OrionGeniePlusV2ReviewDetailModule_ProvideUniversalCheckoutNavigator$orion_ui_releaseFactory(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<RemoteConfiguration> jVar, j<a> jVar2) {
        this.module = orionGeniePlusV2ReviewDetailModule;
        this.remoteConfigProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static OrionGeniePlusV2ReviewDetailModule_ProvideUniversalCheckoutNavigator$orion_ui_releaseFactory create(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<RemoteConfiguration> jVar, j<a> jVar2) {
        return new OrionGeniePlusV2ReviewDetailModule_ProvideUniversalCheckoutNavigator$orion_ui_releaseFactory(orionGeniePlusV2ReviewDetailModule, jVar, jVar2);
    }

    public static GeniePlusV2PaymentsUniversalCheckoutNavigator provideUniversalCheckoutNavigator$orion_ui_release(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, RemoteConfiguration remoteConfiguration, a aVar) {
        return (GeniePlusV2PaymentsUniversalCheckoutNavigator) i.e(orionGeniePlusV2ReviewDetailModule.provideUniversalCheckoutNavigator$orion_ui_release(remoteConfiguration, aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeniePlusV2PaymentsUniversalCheckoutNavigator m870get() {
        return provideUniversalCheckoutNavigator$orion_ui_release(this.module, (RemoteConfiguration) this.remoteConfigProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}
