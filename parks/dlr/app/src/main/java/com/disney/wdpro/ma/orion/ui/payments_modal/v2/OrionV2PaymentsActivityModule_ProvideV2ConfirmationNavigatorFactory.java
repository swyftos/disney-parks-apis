package com.disney.wdpro.ma.orion.ui.payments_modal.v2;

import com.disney.wdpro.ma.orion.payments.ui.navigation.OrionPaymentConfirmationNavigator;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.OrionV2PaymentConfirmedBindingHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionV2PaymentsActivityModule_ProvideV2ConfirmationNavigatorFactory implements e<OrionPaymentConfirmationNavigator> {
    private final j<OrionV2PaymentConfirmedBindingHelper> bindingHelperProvider;
    private final OrionV2PaymentsActivityModule module;

    private OrionV2PaymentsActivityModule_ProvideV2ConfirmationNavigatorFactory(OrionV2PaymentsActivityModule orionV2PaymentsActivityModule, j<OrionV2PaymentConfirmedBindingHelper> jVar) {
        this.module = orionV2PaymentsActivityModule;
        this.bindingHelperProvider = jVar;
    }

    public static OrionV2PaymentsActivityModule_ProvideV2ConfirmationNavigatorFactory create(OrionV2PaymentsActivityModule orionV2PaymentsActivityModule, j<OrionV2PaymentConfirmedBindingHelper> jVar) {
        return new OrionV2PaymentsActivityModule_ProvideV2ConfirmationNavigatorFactory(orionV2PaymentsActivityModule, jVar);
    }

    public static OrionPaymentConfirmationNavigator provideV2ConfirmationNavigator(OrionV2PaymentsActivityModule orionV2PaymentsActivityModule, OrionV2PaymentConfirmedBindingHelper orionV2PaymentConfirmedBindingHelper) {
        return (OrionPaymentConfirmationNavigator) i.e(orionV2PaymentsActivityModule.provideV2ConfirmationNavigator(orionV2PaymentConfirmedBindingHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentConfirmationNavigator m721get() {
        return provideV2ConfirmationNavigator(this.module, (OrionV2PaymentConfirmedBindingHelper) this.bindingHelperProvider.get());
    }
}
