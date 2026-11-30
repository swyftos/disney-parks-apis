package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.OrionPamPaymentsUniversalCheckoutNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentFragmentModule_ProvideUniversalCheckoutNavigator$orion_pam_payments_releaseFactory implements e<OrionPamPaymentsUniversalCheckoutNavigator> {
    private final j<a> appVersionUtilsProvider;
    private final OrionPamOneClickPaymentFragmentModule module;
    private final j<RemoteConfiguration> remoteConfigProvider;

    private OrionPamOneClickPaymentFragmentModule_ProvideUniversalCheckoutNavigator$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule, j<RemoteConfiguration> jVar, j<a> jVar2) {
        this.module = orionPamOneClickPaymentFragmentModule;
        this.remoteConfigProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static OrionPamOneClickPaymentFragmentModule_ProvideUniversalCheckoutNavigator$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule, j<RemoteConfiguration> jVar, j<a> jVar2) {
        return new OrionPamOneClickPaymentFragmentModule_ProvideUniversalCheckoutNavigator$orion_pam_payments_releaseFactory(orionPamOneClickPaymentFragmentModule, jVar, jVar2);
    }

    public static OrionPamPaymentsUniversalCheckoutNavigator provideUniversalCheckoutNavigator$orion_pam_payments_release(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule, RemoteConfiguration remoteConfiguration, a aVar) {
        return (OrionPamPaymentsUniversalCheckoutNavigator) i.e(orionPamOneClickPaymentFragmentModule.provideUniversalCheckoutNavigator$orion_pam_payments_release(remoteConfiguration, aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentsUniversalCheckoutNavigator m164get() {
        return provideUniversalCheckoutNavigator$orion_pam_payments_release(this.module, (RemoteConfiguration) this.remoteConfigProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}
