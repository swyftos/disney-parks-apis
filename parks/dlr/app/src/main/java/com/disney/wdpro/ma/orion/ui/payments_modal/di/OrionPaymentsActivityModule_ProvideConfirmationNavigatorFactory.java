package com.disney.wdpro.ma.orion.ui.payments_modal.di;

import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionPaymentConfirmationNavigator;
import com.disney.wdpro.ma.orion.ui.confirmation.mapper.OrionPaymentConfirmedBindingHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentsActivityModule_ProvideConfirmationNavigatorFactory implements e<OrionPaymentConfirmationNavigator> {
    private final j<OrionPaymentConfirmedBindingHelper> bindingHelperProvider;
    private final OrionPaymentsActivityModule module;

    private OrionPaymentsActivityModule_ProvideConfirmationNavigatorFactory(OrionPaymentsActivityModule orionPaymentsActivityModule, j<OrionPaymentConfirmedBindingHelper> jVar) {
        this.module = orionPaymentsActivityModule;
        this.bindingHelperProvider = jVar;
    }

    public static OrionPaymentsActivityModule_ProvideConfirmationNavigatorFactory create(OrionPaymentsActivityModule orionPaymentsActivityModule, j<OrionPaymentConfirmedBindingHelper> jVar) {
        return new OrionPaymentsActivityModule_ProvideConfirmationNavigatorFactory(orionPaymentsActivityModule, jVar);
    }

    public static OrionPaymentConfirmationNavigator provideConfirmationNavigator(OrionPaymentsActivityModule orionPaymentsActivityModule, OrionPaymentConfirmedBindingHelper orionPaymentConfirmedBindingHelper) {
        return (OrionPaymentConfirmationNavigator) i.e(orionPaymentsActivityModule.provideConfirmationNavigator(orionPaymentConfirmedBindingHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentConfirmationNavigator m718get() {
        return provideConfirmationNavigator(this.module, (OrionPaymentConfirmedBindingHelper) this.bindingHelperProvider.get());
    }
}
