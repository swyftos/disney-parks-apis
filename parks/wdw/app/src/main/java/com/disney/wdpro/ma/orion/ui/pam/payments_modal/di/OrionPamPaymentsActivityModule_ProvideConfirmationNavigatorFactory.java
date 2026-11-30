package com.disney.wdpro.ma.orion.ui.pam.payments_modal.di;

import com.disney.wdpro.ma.orion.pam.payments.ui.navigation.OrionPamPaymentConfirmationNavigator;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.mapper.PlanningPaymentConfirmedBindingHelper;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionPamPaymentsActivityModule_ProvideConfirmationNavigatorFactory implements e<OrionPamPaymentConfirmationNavigator> {
    private final j<PlanningPaymentConfirmedBindingHelper> bindingHelperProvider;
    private final OrionPamPaymentsActivityModule module;

    private OrionPamPaymentsActivityModule_ProvideConfirmationNavigatorFactory(OrionPamPaymentsActivityModule orionPamPaymentsActivityModule, j<PlanningPaymentConfirmedBindingHelper> jVar) {
        this.module = orionPamPaymentsActivityModule;
        this.bindingHelperProvider = jVar;
    }

    public static OrionPamPaymentsActivityModule_ProvideConfirmationNavigatorFactory create(OrionPamPaymentsActivityModule orionPamPaymentsActivityModule, j<PlanningPaymentConfirmedBindingHelper> jVar) {
        return new OrionPamPaymentsActivityModule_ProvideConfirmationNavigatorFactory(orionPamPaymentsActivityModule, jVar);
    }

    public static OrionPamPaymentConfirmationNavigator provideConfirmationNavigator(OrionPamPaymentsActivityModule orionPamPaymentsActivityModule, PlanningPaymentConfirmedBindingHelper planningPaymentConfirmedBindingHelper) {
        return (OrionPamPaymentConfirmationNavigator) i.e(orionPamPaymentsActivityModule.provideConfirmationNavigator(planningPaymentConfirmedBindingHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentConfirmationNavigator m574get() {
        return provideConfirmationNavigator(this.module, (PlanningPaymentConfirmedBindingHelper) this.bindingHelperProvider.get());
    }
}
