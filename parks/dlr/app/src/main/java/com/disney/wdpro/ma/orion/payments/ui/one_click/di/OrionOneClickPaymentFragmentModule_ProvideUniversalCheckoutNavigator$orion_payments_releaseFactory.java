package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionPaymentsUniversalCheckoutNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentFragmentModule_ProvideUniversalCheckoutNavigator$orion_payments_releaseFactory implements e<OrionPaymentsUniversalCheckoutNavigator> {
    private final j<a> appVersionUtilsProvider;
    private final OrionOneClickPaymentFragmentModule module;
    private final j<RemoteConfiguration> remoteConfigProvider;

    private OrionOneClickPaymentFragmentModule_ProvideUniversalCheckoutNavigator$orion_payments_releaseFactory(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule, j<RemoteConfiguration> jVar, j<a> jVar2) {
        this.module = orionOneClickPaymentFragmentModule;
        this.remoteConfigProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static OrionOneClickPaymentFragmentModule_ProvideUniversalCheckoutNavigator$orion_payments_releaseFactory create(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule, j<RemoteConfiguration> jVar, j<a> jVar2) {
        return new OrionOneClickPaymentFragmentModule_ProvideUniversalCheckoutNavigator$orion_payments_releaseFactory(orionOneClickPaymentFragmentModule, jVar, jVar2);
    }

    public static OrionPaymentsUniversalCheckoutNavigator provideUniversalCheckoutNavigator$orion_payments_release(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule, RemoteConfiguration remoteConfiguration, a aVar) {
        return (OrionPaymentsUniversalCheckoutNavigator) i.e(orionOneClickPaymentFragmentModule.provideUniversalCheckoutNavigator$orion_payments_release(remoteConfiguration, aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentsUniversalCheckoutNavigator m42get() {
        return provideUniversalCheckoutNavigator$orion_payments_release(this.module, (RemoteConfiguration) this.remoteConfigProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}
